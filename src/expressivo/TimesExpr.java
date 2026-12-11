package expressivo;

/**
 * Immutable AST variant representing multiplication ({@code left * right}).
 *
 * <p>Abstraction Function:
 * AF(left, right) = product of {@code left} and {@code right}.
 *
 * <p>Representation Invariant:
 * {@code left != null && right != null}.
 *
 * <p>Safety from Rep Exposure:
 * {@code left} and {@code right} are {@code private final} references to immutable
 * {@code Expression} objects.
 */
public final class TimesExpr implements Expression {

    private final Expression left;
    private final Expression right;

    /**
     * Constructs a {@code TimesExpr}.
     *
     * @param left  left operand expression
     * @param right right operand expression
     */
    public TimesExpr(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null && right != null : "TimesExpr operands must not be null";
    }

    /**
     * Recursively formats this product expression without using {@code instanceof}.
     *
     * @return formatted product string
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " * " + right.toString() + ")";
    }

    /**
     * Recursively checks structural equality with another {@code TimesExpr}.
     *
     * @param thatObject object to compare against
     * @return {@code true} if both operands are structurally equal
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof TimesExpr)) {
            return false;
        }
        TimesExpr that = (TimesExpr) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    /**
     * Recursively computes hash code from {@code left} and {@code right}
     * without using {@code instanceof}.
     *
     * @return hash code of this product expression
     */
    @Override
    public int hashCode() {
        return 37 * left.hashCode() + right.hashCode();
    }
}