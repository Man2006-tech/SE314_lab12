package expressivo;

/**
 * Immutable, recursive abstract data type representing a mathematical expression
 * as an abstract syntax tree (AST).
 *
 * <p>Concrete syntax such as parentheses and whitespace is not represented in the AST;
 * grouping is determined by the tree structure.
 *
 * <p>Datatype definition:
 * <pre>
 * Expression = NumberExpr(value: double)
 *            + VariableExpr(name: String)
 *            + PlusExpr(left: Expression, right: Expression)
 *            + TimesExpr(left: Expression, right: Expression)
 * </pre>
 */
public interface Expression {

    /**
     * Creates a numeric literal expression.
     *
     * @param value finite real number value; must not be NaN or infinite
     * @return an immutable {@code Expression} representing {@code value}
     */
    static Expression number(double value) {
        return new NumberExpr(value);
    }

    /**
     * Creates a variable expression.
     *
     * @param name non-empty alphabetic variable name ({@code [A-Za-z]+})
     * @return an immutable {@code Expression} representing {@code name}
     */
    static Expression variable(String name) {
        return new VariableExpr(name);
    }

    /**
     * Produces a sum expression representing {@code left + right}.
     *
     * @param left  left operand expression; must not be null
     * @param right right operand expression; must not be null
     * @return an immutable {@code Expression} representing {@code left + right}
     */
    static Expression plus(Expression left, Expression right) {
        return new PlusExpr(left, right);
    }

    /**
     * Produces a product expression representing {@code left * right}.
     *
     * @param left  left operand expression; must not be null
     * @param right right operand expression; must not be null
     * @return an immutable {@code Expression} representing {@code left * right}
     */
    static Expression times(Expression left, Expression right) {
        return new TimesExpr(left, right);
    }

    /**
     * Returns a string representation of this expression preserving its
     * mathematical meaning and grouping.
     *
     * <p>Formatting specification:
     * <ul>
     *   <li>Numeric literals use {@code Double.toString(value)}.</li>
     *   <li>Variables use {@code name}.</li>
     *   <li>Sums use {@code "(" + left.toString() + " + " + right.toString() + ")"}.</li>
     *   <li>Products use {@code "(" + left.toString() + " * " + right.toString() + ")"}.</li>
     * </ul>
     *
     * @return string representation of this expression
     */
    @Override
    String toString();

    /**
     * Checks structural equality with another object.
     *
     * <p>Two expressions are structurally equal if and only if they have the same
     * AST shape, contain the same numbers and variables in the same left-to-right
     * order, and have the same grouping. For example, {@code 1 + x} is not equal to
     * {@code x + 1}, and {@code (3 + 4) + 5} is not equal to {@code 3 + (4 + 5)},
     * whereas {@code 1 + x} equals {@code 1.000 + x}. Numbers are compared with
     * {@code Double.compare}. Equal expressions also satisfy observational equality.
     *
     * @param thatObject object to compare against
     * @return {@code true} if {@code thatObject} is structurally equal to this expression
     */
    @Override
    boolean equals(Object thatObject);

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * @return hash code of this expression
     */
    @Override
    int hashCode();

	static Expression parse(String input) {
		// TODO Auto-generated method stub
		return null;
	}
}