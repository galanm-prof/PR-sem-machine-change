// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Pr/src/Anasint2.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint2}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Anasint2Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint2#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint2.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint2.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#decl_var}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_var(Anasint2.Decl_varContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#decl_vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_vars(Anasint2.Decl_varsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Anasint2.TypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code values}
	 * labeled alternative in {@link Anasint2#formulaformulaformulaformulaformula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValues(Anasint2.ValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#numberValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberValues(Anasint2.NumberValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#symbolValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSymbolValues(Anasint2.SymbolValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#constraints}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraints(Anasint2.ConstraintsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#constraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraint(Anasint2.ConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#rules}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRules(Anasint2.RulesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#rl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRl(Anasint2.RlContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(Anasint2.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#relation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelation(Anasint2.RelationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenFormula(Anasint2.ParenFormulaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AndFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndFormula(Anasint2.AndFormulaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RelationFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationFormula(Anasint2.RelationFormulaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NotFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotFormula(Anasint2.NotFormulaContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrFormula}
	 * labeled alternative in {@link Anasint2#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrFormula(Anasint2.OrFormulaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#process}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProcess(Anasint2.ProcessContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#location}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocation(Anasint2.LocationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint2.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint2.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#actions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActions(Anasint2.ActionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(Anasint2.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#check}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCheck(Anasint2.CheckContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#constraint_refs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraint_refs(Anasint2.Constraint_refsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#numbers}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumbers(Anasint2.NumbersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint2#waiting}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWaiting(Anasint2.WaitingContext ctx);
}