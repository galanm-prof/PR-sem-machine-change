// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Pr/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Anasint}.
 */
public interface AnasintListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(Anasint.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(Anasint.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void enterVariables(Anasint.VariablesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 */
	void exitVariables(Anasint.VariablesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#decl_var}.
	 * @param ctx the parse tree
	 */
	void enterDecl_var(Anasint.Decl_varContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#decl_var}.
	 * @param ctx the parse tree
	 */
	void exitDecl_var(Anasint.Decl_varContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void enterDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 */
	void exitDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Anasint.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Anasint.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#values}.
	 * @param ctx the parse tree
	 */
	void enterValues(Anasint.ValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#values}.
	 * @param ctx the parse tree
	 */
	void exitValues(Anasint.ValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#numberValues}.
	 * @param ctx the parse tree
	 */
	void enterNumberValues(Anasint.NumberValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#numberValues}.
	 * @param ctx the parse tree
	 */
	void exitNumberValues(Anasint.NumberValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#symbolValues}.
	 * @param ctx the parse tree
	 */
	void enterSymbolValues(Anasint.SymbolValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#symbolValues}.
	 * @param ctx the parse tree
	 */
	void exitSymbolValues(Anasint.SymbolValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#constraints}.
	 * @param ctx the parse tree
	 */
	void enterConstraints(Anasint.ConstraintsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#constraints}.
	 * @param ctx the parse tree
	 */
	void exitConstraints(Anasint.ConstraintsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#constraint}.
	 * @param ctx the parse tree
	 */
	void enterConstraint(Anasint.ConstraintContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#constraint}.
	 * @param ctx the parse tree
	 */
	void exitConstraint(Anasint.ConstraintContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#rules}.
	 * @param ctx the parse tree
	 */
	void enterRules(Anasint.RulesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#rules}.
	 * @param ctx the parse tree
	 */
	void exitRules(Anasint.RulesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#rl}.
	 * @param ctx the parse tree
	 */
	void enterRl(Anasint.RlContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#rl}.
	 * @param ctx the parse tree
	 */
	void exitRl(Anasint.RlContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(Anasint.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(Anasint.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#relation}.
	 * @param ctx the parse tree
	 */
	void enterRelation(Anasint.RelationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#relation}.
	 * @param ctx the parse tree
	 */
	void exitRelation(Anasint.RelationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#formula}.
	 * @param ctx the parse tree
	 */
	void enterFormula(Anasint.FormulaContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#formula}.
	 * @param ctx the parse tree
	 */
	void exitFormula(Anasint.FormulaContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#process}.
	 * @param ctx the parse tree
	 */
	void enterProcess(Anasint.ProcessContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#process}.
	 * @param ctx the parse tree
	 */
	void exitProcess(Anasint.ProcessContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#location}.
	 * @param ctx the parse tree
	 */
	void enterLocation(Anasint.LocationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#location}.
	 * @param ctx the parse tree
	 */
	void exitLocation(Anasint.LocationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void enterInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 */
	void exitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#actions}.
	 * @param ctx the parse tree
	 */
	void enterActions(Anasint.ActionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#actions}.
	 * @param ctx the parse tree
	 */
	void exitActions(Anasint.ActionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 */
	void enterAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 */
	void exitAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#check}.
	 * @param ctx the parse tree
	 */
	void enterCheck(Anasint.CheckContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#check}.
	 * @param ctx the parse tree
	 */
	void exitCheck(Anasint.CheckContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#constraint_refs}.
	 * @param ctx the parse tree
	 */
	void enterConstraint_refs(Anasint.Constraint_refsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#constraint_refs}.
	 * @param ctx the parse tree
	 */
	void exitConstraint_refs(Anasint.Constraint_refsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#numbers}.
	 * @param ctx the parse tree
	 */
	void enterNumbers(Anasint.NumbersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#numbers}.
	 * @param ctx the parse tree
	 */
	void exitNumbers(Anasint.NumbersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Anasint#waiting}.
	 * @param ctx the parse tree
	 */
	void enterWaiting(Anasint.WaitingContext ctx);
	/**
	 * Exit a parse tree produced by {@link Anasint#waiting}.
	 * @param ctx the parse tree
	 */
	void exitWaiting(Anasint.WaitingContext ctx);
}