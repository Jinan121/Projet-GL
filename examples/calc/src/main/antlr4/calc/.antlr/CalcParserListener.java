// Generated from /home/pride/Projet_GL/examples/calc/src/main/antlr4/calc/CalcParser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CalcParser}.
 */
public interface CalcParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CalcParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(CalcParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalcParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(CalcParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalcParser#sum_expr}.
	 * @param ctx the parse tree
	 */
	void enterSum_expr(CalcParser.Sum_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalcParser#sum_expr}.
	 * @param ctx the parse tree
	 */
	void exitSum_expr(CalcParser.Sum_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalcParser#mult_expr}.
	 * @param ctx the parse tree
	 */
	void enterMult_expr(CalcParser.Mult_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalcParser#mult_expr}.
	 * @param ctx the parse tree
	 */
	void exitMult_expr(CalcParser.Mult_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CalcParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(CalcParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link CalcParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(CalcParser.LiteralContext ctx);
}