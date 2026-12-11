package expressivo;

/**
 * Immutable AST variant representing a variable.
 *
 * <p>Abstraction Function:
 * AF(name) = variable named {@code name}.
 *
 * <p>Representation Invariant:
 * {@code name != null && name.matches("[A-Za-z]+")}.
 *
 * <p>Safety from Rep Exposure:
 * {@code name} is {@code private final} and {@code String} is immutable.
 */
public final class VariableExpr implements Expression {

    private final String name;

    /**
     * Constructs a {@code VariableExpr}.
     *
     * @param name non-empty alphabetic variable name
     */
    public VariableExpr(String name) {
        this.name = name;
        checkRep();
    }

    private void checkRep() {
        assert name != null && name.matches("[A-Za-z]+") : "Variable name must be alphabetic";
    }

    /**
     * Returns this variable's name without using {@code instanceof}.
     *
     * @return variable name
     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Checks structural equality with another {@code VariableExpr}.
     *
     * @param thatObject object to compare against
     * @return {@code true} if {@code thatObject} is a {@code VariableExpr} with the same name
     */
    @Override
    public boolean equals(Object thatObject) {
        if (!(thatObject instanceof VariableExpr)) {
            return false;
        }
        VariableExpr that = (VariableExpr) thatObject;
        return this.name.equals(that.name);
    }

    /**
     * Computes hash code from {@code name} without using {@code instanceof}.
     *
     * @return hash code of this variable
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}