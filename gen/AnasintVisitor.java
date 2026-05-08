// Generated from C:/Investigacion/ProyectosGenerativeAI/LP/SemanticAnaliser/Gemini-2.5-pro/Pr/src/Anasint.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Anasint}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AnasintVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Anasint#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(Anasint.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#variables}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariables(Anasint.VariablesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#decl_var}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_var(Anasint.Decl_varContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#decl_vars}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecl_vars(Anasint.Decl_varsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Anasint.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#values}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValues(Anasint.ValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#numberValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberValues(Anasint.NumberValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#symbolValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSymbolValues(Anasint.SymbolValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#constraints}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraints(Anasint.ConstraintsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#constraint}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraint(Anasint.ConstraintContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#rules}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRules(Anasint.RulesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#rl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRl(Anasint.RlContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(Anasint.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#relation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelation(Anasint.RelationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#formula}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormula(Anasint.FormulaContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#process}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProcess(Anasint.ProcessContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#location}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocation(Anasint.LocationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#instructions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstructions(Anasint.InstructionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(Anasint.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#actions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActions(Anasint.ActionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#assignments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignments(Anasint.AssignmentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#check}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCheck(Anasint.CheckContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#constraint_refs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstraint_refs(Anasint.Constraint_refsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#numbers}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumbers(Anasint.NumbersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Anasint#waiting}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWaiting(Anasint.WaitingContext ctx);
}