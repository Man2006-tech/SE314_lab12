package expressivo;

/**
 * Immutable AST variant representing a numeric literal.
 *
 * <p>Abstraction Function:
 * AF(value) = real number {@code value}.
 *
 * <p>Representation Invariant:
 * {@code Double.isFinite(value)} is true.
 *
 * <p>Safety from Rep Exposure:
 * {@code value} is {@code private final} and a primitive {@code double}.
 */
public final class NumberExpr implements Expression {

    private final double value;

    /**
     * Constructs a {@code NumberExpr}.
     *
     * @param value finite double value
     */
    public NumberExpr(double value) {
        this.value = value;
        checkRep();
    }

    private void checkRep() {
        assert Double.isFinite(value) : "NumberExpr value must be finite";
    }

    /**
     * Formats this numeric literal without using {@code instanceof}.
     *
     * @return string representation of {@code value}
     */
    @Override
    public String toString() {
        return Double.toString(value);
    }

    /**
     * Checks structural equality with another {@code NumberExpr}.
     *
     * @param thatObject object to compare against
     * @return {@code true} if {@code thatObject} is a {@code NumberExpr} with equal value
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof NumberExpr)) {
            return false;
        }
        NumberExpr that = (NumberExpr) thatObject;
        return Double.compare(this.value, that.value) == 0;
    }

    /**
     * Computes hash code from {@code value} without using {@code instanceof}.
     *
     * @return hash code of this number
     */
    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}