// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Pr/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint2}.
 */
public interface Anasint2Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint2.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint2.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint2.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#decl_var}.
	 * @param ctx the parse tree
	 */
	void enterDecl_var(Anasint2.Decl_varContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#decl_var}.
	 * @param ctx the parse tree
	 */
	void exitDecl_var(Anasint2.Decl_varContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 */
	void enterDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 */
	void exitDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Anasint2.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Anasint2.TypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code values}
	 * labeled alternative in {@link Anasint2#formulaformulaformulaformulaformula}.
	 * @param ctx the parse tree
	 */
	void enterValues(Anasint2.ValuesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code values}
	 * labeled alternative in {@link Anasint2#formulaformulaformulaformulaformula}.
	 * @param ctx the parse tree
	 */
	void exitValues(Anasint2.ValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#numberValues}.
	 * @param ctx the parse tree
	 */
	void enterNumberValues(Anasint2.NumberValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#numberValues}.
	 * @param ctx the parse tree
	 */
	void exitNumberValues(Anasint2.NumberValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#symbolValues}.
	 * @param ctx the parse tree
	 */
	void enterSymbolValues(Anasint2.SymbolValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#symbolValues}.
	 * @param ctx the parse tree
	 */
	void exitSymbolValues(Anasint2.SymbolValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#constraints}.
	 * @param ctx the parse tree
	 */
	void enterConstraints(Anasint2.ConstraintsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#constraints}.
	 * @param ctx the parse tree
	 */
	void exitConstraints(Anasint2.ConstraintsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#constraint}.
	 * @param ctx the parse tree
	 */
	void enterConstraint(Anasint2.ConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#constraint}.
	 * @param ctx the parse tree
	 */
	void exitConstraint(Anasint2.ConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#rules}.
	 * @param ctx the parse tree
	 */
	void enterRules(Anasint2.RulesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#rules}.
	 * @param ctx the parse tree
	 */
	void exitRules(Anasint2.RulesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#rl}.
	 * @param ctx the parse tree
	 */
	void enterRl(Anasint2.RlContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#rl}.
	 * @param ctx the parse tree
	 */
	void exitRl(Anasint2.RlContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(Anasint2.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(Anasint2.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#relation}.
	 * @param ctx the parse tree
	 */
	void enterRelation(Anasint2.RelationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#relation}.
	 * @param ctx the parse tree
	 */
	void exitRelation(Anasint2.RelationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void enterParenFormula(Anasint2.ParenFormulaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void exitParenFormula(Anasint2.ParenFormulaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AndFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void enterAndFormula(Anasint2.AndFormulaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AndFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void exitAndFormula(Anasint2.AndFormulaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RelationFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void enterRelationFormula(Anasint2.RelationFormulaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RelationFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void exitRelationFormula(Anasint2.RelationFormulaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NotFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void enterNotFormula(Anasint2.NotFormulaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NotFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void exitNotFormula(Anasint2.NotFormulaContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OrFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void enterOrFormula(Anasint2.OrFormulaContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 */
	void exitOrFormula(Anasint2.OrFormulaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#process}.
	 * @param ctx the parse tree
	 */
	void enterProcess(Anasint2.ProcessContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#process}.
	 * @param ctx the parse tree
	 */
	void exitProcess(Anasint2.ProcessContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#location}.
	 * @param ctx the parse tree
	 */
	void enterLocation(Anasint2.LocationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#location}.
	 * @param ctx the parse tree
	 */
	void exitLocation(Anasint2.LocationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint2.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint2.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#actions}.
	 * @param ctx the parse tree
	 */
	void enterActions(Anasint2.ActionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#actions}.
	 * @param ctx the parse tree
	 */
	void exitActions(Anasint2.ActionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#assignments}.
	 * @param ctx the parse tree
	 */
	void enterAssignments(Anasint2.AssignmentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#assignments}.
	 * @param ctx the parse tree
	 */
	void exitAssignments(Anasint2.AssignmentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#check}.
	 * @param ctx the parse tree
	 */
	void enterCheck(Anasint2.CheckContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#check}.
	 * @param ctx the parse tree
	 */
	void exitCheck(Anasint2.CheckContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#constraint_refs}.
	 * @param ctx the parse tree
	 */
	void enterConstraint_refs(Anasint2.Constraint_refsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#constraint_refs}.
	 * @param ctx the parse tree
	 */
	void exitConstraint_refs(Anasint2.Constraint_refsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#numbers}.
	 * @param ctx the parse tree
	 */
	void enterNumbers(Anasint2.NumbersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#numbers}.
	 * @param ctx the parse tree
	 */
	void exitNumbers(Anasint2.NumbersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint2#waiting}.
	 * @param ctx the parse tree
	 */
	void enterWaiting(Anasint2.WaitingContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint2#waiting}.
	 * @param ctx the parse tree
	 */
	void exitWaiting(Anasint2.WaitingContext ctx);
}