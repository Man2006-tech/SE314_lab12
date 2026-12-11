package expressivo;

/**
 * Immutable AST variant representing addition ({@code left + right}).
 *
 * <p>Abstraction Function:
 * AF(left, right) = sum of {@code left} and {@code right}.
 *
 * <p>Representation Invariant:
 * {@code left != null && right != null}.
 *
 * <p>Safety from Rep Exposure:
 * {@code left} and {@code right} are {@code private final} references to immutable
 * {@code Expression} objects.
 */
public final class PlusExpr implements Expression {

    private final Expression left;
    private final Expression right;

    /**
     * Constructs a {@code PlusExpr}.
     *
     * @param left  left operand expression
     * @param right right operand expression
     */
    public PlusExpr(Expression left, Expression right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null && right != null : "PlusExpr operands must not be null";
    }

    /**
     * Recursively formats this sum expression without using {@code instanceof}.
     *
     * @return formatted sum string
     */
    @Override
    public String toString() {
        return "(" + left.toString() + " + " + right.toString() + ")";
    }

    /**
     * Recursively checks structural equality with another {@code PlusExpr}.
     *
     * @param thatObject object to compare against
     * @return {@code true} if both operands are structurally equal
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof PlusExpr)) {
            return false;
        }
        PlusExpr that = (PlusExpr) thatObject;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    /**
     * Recursively computes hash code from {@code left} and {@code right}
     * without using {@code instanceof}.
     *
     * @return hash code of this sum expression
     */
    @Override
    public int hashCode() {
        return 31 * left.hashCode() + right.hashCode();
    }
}