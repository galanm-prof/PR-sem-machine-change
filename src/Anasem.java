import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.*;
import java.util.stream.Collectors;

public class Anasem extends AnasintBaseVisitor<Object> {

    private final ProgramState programState = new ProgramState();
    private boolean isInconsistent = false;
    private boolean isNonTerminating = false;

    public void analyze(Anasint.ProgramContext tree) {
        this.visit(tree);
        System.out.println("--- Analysis Results ---");
        System.out.println("Inconsistent: " + isInconsistent);
        System.out.println("Non-terminating: " + isNonTerminating);
        System.out.println("------------------------");
    }

    // Entry point: visit declarations first, then the process
    @Override
    public Object visitProgram(Anasint.ProgramContext ctx) {
        visit(ctx.variables());
        visit(ctx.constraints());
        visit(ctx.rules());
        visit(ctx.process());
        return null;
    }
    private List<TerminalNode>flattenNumbers(Anasint.NumberValuesContext ctx){
        List<TerminalNode>res=new ArrayList<>();
        if (ctx!=null){
            res.add(ctx.NUMBER());
            res.addAll(flattenNumbers(ctx.numberValues()));
        }
        return res;
    }
    private List<TerminalNode>flattenSymbols(Anasint.SymbolValuesContext ctx){
        List<TerminalNode>res=new ArrayList<>();
        if (ctx!=null){
            res.add(ctx.IDENT());
            res.addAll(flattenSymbols(ctx.symbolValues()));
        }
        return res;
    }
    // Store variable declarations
    @Override
    public Object visitDecl_var(Anasint.Decl_varContext ctx) {
        String varName = ctx.IDENT().getText();
        Set<String> values = new HashSet<>();
        if (ctx.type().values() != null) {
            if (ctx.type().values().numberValues() != null) {
                // Simplified: collecting all numbers as strings
                values.addAll(flattenNumbers(ctx.type().values().numberValues()).stream()
                        .map(node -> node.getText()).collect(Collectors.toSet()));
            }
            if (ctx.type().values().symbolValues() != null) {
                values.addAll(flattenSymbols(ctx.type().values().symbolValues()).stream()
                        .map(node -> node.getText()).collect(Collectors.toSet()));
            }
        }
        programState.variables.put(varName, values);
        return null;
    }

    // Store constraints by their ID
    @Override
    public Object visitConstraint(Anasint.ConstraintContext ctx) {
        int id = Integer.parseInt(ctx.NUMBER().getText());
        programState.constraints.put(id, ctx);
        return null;
    }

    // Store rules
    @Override
    public Object visitRl(Anasint.RlContext ctx) {
        programState.rules.add(ctx);
        return null;
    }

    // --- Process Simulation ---

    @Override
    public Object visitAssignments(Anasint.AssignmentsContext ctx) {
        Set<Map<String, Object>> nextState = new HashSet<>();
        for (Map<String, Object> component : programState.getCurrentState()) {
            Map<String, Object> newComponent = new HashMap<>(component);
            Anasint.AssignmentsContext current = ctx;
            while (current != null) {
                String varName = current.assignment().IDENT().getText();
                String value = current.assignment().term().getText();
                newComponent.put(varName, value);
                current = current.assignments();
            }
            nextState.add(newComponent);
        }
        programState.setCurrentState(nextState);
        return null;
    }

    @Override
    public Object visitCheck(Anasint.CheckContext ctx) {
        List<Integer> constraintIds = new ArrayList<>();
        Anasint.NumbersContext nums = ctx.constraint_refs().numbers();
        while(nums != null) {
            constraintIds.add(Integer.parseInt(nums.NUMBER().getText()));
            nums = nums.numbers();
        }

        for (int id : constraintIds) {
            Anasint.ConstraintContext constraint = programState.constraints.get(id);
            if (constraint == null) {
                System.err.println("Warning: Constraint " + id + " not found.");
                continue;
            }
            for (Map<String, Object> component : programState.getCurrentState()) {
                TriValue result = evaluateFormula(constraint.formula(0), component).implies(evaluateFormula(constraint.formula(1), component));
                if (result != TriValue.TRUE) {
                    isInconsistent = true;
                    System.out.println("Inconsistency found at check(" + id + "). Reason: " + result);
                    return null; // Stop checking on first failure
                }
            }
        }
        return null;
    }

    @Override
    public Object visitWaiting(Anasint.WaitingContext ctx) {
        final int MAX_RULE_ITERATIONS = 100; // Safety break for potential cycles
        int iterations = 0;

        while (iterations < MAX_RULE_ITERATIONS) {
            // 1. Check if wait condition is met for all components
            boolean allMet = programState.getCurrentState().stream()
                    .allMatch(component -> evaluateFormula(ctx.formula(), component) == TriValue.TRUE);

            if (allMet) {
                System.out.println("Wait condition met. Terminating wait.");
                return null; // Wait terminates successfully
            }

            // 2. Find and apply enabled rules
            Set<Map<String, Object>> nextState = new HashSet<>();
            boolean ruleApplied = false;

            for (Map<String, Object> component : programState.getCurrentState()) {
                List<Anasint.RlContext> enabledRules = new ArrayList<>();
                for (Anasint.RlContext rule : programState.rules) {
                    if (evaluateFormula(rule.formula(), component) == TriValue.TRUE) {
                        enabledRules.add(rule);
                    }
                }

                if (enabledRules.isEmpty()) {
                    // If no rules are enabled for this component, it carries over as is
                    nextState.add(component);
                } else {
                    ruleApplied = true;
                    // Apply each enabled rule to the component, creating a new component for each
                    for (Anasint.RlContext enabledRule : enabledRules) {
                        Map<String, Object> newComponent = new HashMap<>(component);
                        // Apply actions
                        Anasint.AssignmentsContext assignments = enabledRule.actions().assignments();
                        while (assignments != null) {
                            String varName = assignments.assignment().IDENT().getText();
                            String value = assignments.assignment().term().getText();
                            newComponent.put(varName, value);
                            assignments = assignments.assignments();
                        }
                        nextState.add(newComponent);
                    }
                }
            }

            // 3. Check for termination
            if (!ruleApplied) {
                // If the condition is not met and no rules can be applied, it's a non-terminating wait
                isNonTerminating = true;
                System.out.println("Non-termination found. Wait condition not met and no rules are enabled.");
                return null;
            }

            programState.setCurrentState(nextState);
            iterations++;
        }
        if(iterations == MAX_RULE_ITERATIONS){
            isNonTerminating = true;
            System.out.println("Non-termination found. Reached max rule application iterations in wait.");
        }
        return null;
    }

    // --- Formula and Expression Evaluation ---

    private TriValue evaluateFormula(Anasint.FormulaContext ctx, Map<String, Object> component) {
        if (ctx.relation() != null) {
            return evaluateRelation(ctx.relation(), component);
        }
        if (ctx.NOT() != null) {
            return evaluateFormula(ctx.formula(0), component).not();
        }
        if (ctx.OPENPAREN() != null) {
            return evaluateFormula(ctx.formula(0), component);
        }
        if (ctx.AND() != null) {
            return evaluateFormula(ctx.formula(0), component).and(evaluateFormula(ctx.formula(1), component));
        }
        if (ctx.OR() != null) {
            return evaluateFormula(ctx.formula(0), component).or(evaluateFormula(ctx.formula(1), component));
        }
        return TriValue.UNKNOWN; // Should not happen with valid grammar
    }

    private TriValue evaluateRelation(Anasint.RelationContext ctx, Map<String, Object> component) {
        Object val1 = resolveTerm(ctx.term(0), component);
        Object val2 = resolveTerm(ctx.term(1), component);

        if (val1 == ProgramState.NO_VALUE || val2 == ProgramState.NO_VALUE) {
            return TriValue.UNKNOWN;
        }

        // Assuming numeric comparison for > and < for simplicity
        // A full implementation would handle type checking
        Integer num1 = null, num2 = null;
        try {
            num1 = Integer.parseInt(val1.toString());
            num2 = Integer.parseInt(val2.toString());
        } catch (NumberFormatException e) {
            // Not numbers, can only do equality checks
        }

        if (ctx.EQUAL() != null) {
            return val1.equals(val2) ? TriValue.TRUE : TriValue.FALSE;
        }
        if (ctx.DISTINCT() != null) {
            return !val1.equals(val2) ? TriValue.TRUE : TriValue.FALSE;
        }
        if (ctx.GREATERTHAN() != null) {
            return (num1 != null && num2 != null && num1 > num2) ? TriValue.TRUE : TriValue.FALSE;
        }
        if (ctx.LESSTHAN() != null) {
            return (num1 != null && num2 != null && num1 < num2) ? TriValue.TRUE : TriValue.FALSE;
        }
        return TriValue.UNKNOWN;
    }

    private Object resolveTerm(Anasint.TermContext ctx, Map<String, Object> component) {
        if (ctx.IDENT() != null) {
            return component.getOrDefault(ctx.IDENT().getText(), ProgramState.NO_VALUE);
        }
        if (ctx.NUMBER() != null) {
            return ctx.NUMBER().getText();
        }
        return ProgramState.NO_VALUE; // Should not happen
    }
}