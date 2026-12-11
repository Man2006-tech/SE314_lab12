package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Tests for {@link Expression}: creators, producers, {@code toString()},
 * {@code equals()}, and {@code hashCode()}.
 */
public class ExpressionTest {

    // Partitions:
    // - Number: integer, decimal, equivalent values (1 vs 1.000), distinct values
    // - Variable: single/multiple letters, equal vs different names
    // - Plus & Times: leaf & nested ASTs, left-to-right order (1+x vs x+1),
    //   grouping ((3+4)+5 vs 3+(4+5)), toString(), equals(), hashCode(), observational equality

    @Test
    public void testNumberEqualityAndHashCode() {
        Expression one = Expression.number(1);
        Expression oneDecimal = Expression.number(1.000);
        Expression two = Expression.number(2);

        assertEquals("1.0", one.toString());
        assertEquals(one, oneDecimal);
        assertEquals(one.toString(), oneDecimal.toString());
        assertEquals(one.hashCode(), oneDecimal.hashCode());
        assertNotEquals(one, two);
        assertNotEquals("1.0", one);
    }

    @Test
    public void testVariableEqualityAndHashCode() {
        Expression x1 = Expression.variable("x");
        Expression x2 = Expression.variable("x");
        Expression y = Expression.variable("y");

        assertEquals("x", x1.toString());
        assertEquals(x1, x2);
        assertEquals(x1.hashCode(), x2.hashCode());
        assertNotEquals(x1, y);
        assertNotEquals(x1.hashCode(), y.hashCode());
    }

    @Test
    public void testOrderAndGroupingStructuralEquality() {
        Expression onePlusX = Expression.plus(Expression.number(1), Expression.variable("x"));
        Expression xPlusOne = Expression.plus(Expression.variable("x"), Expression.number(1));
        Expression oneDecimalPlusX = Expression.plus(Expression.number(1.000), Expression.variable("x"));

        assertNotEquals(onePlusX, xPlusOne);
        assertEquals(onePlusX, oneDecimalPlusX);
        assertEquals(onePlusX.toString(), oneDecimalPlusX.toString());
        assertEquals(onePlusX.hashCode(), oneDecimalPlusX.hashCode());

        Expression leftGrouped = Expression.plus(
                Expression.plus(Expression.number(3), Expression.number(4)),
                Expression.number(5));
        Expression rightGrouped = Expression.plus(
                Expression.number(3),
                Expression.plus(Expression.number(4), Expression.number(5)));

        assertNotEquals(leftGrouped, rightGrouped);
        assertEquals(leftGrouped, Expression.plus(
                Expression.plus(Expression.number(3.0), Expression.number(4.0)),
                Expression.number(5.0)));
        assertEquals(leftGrouped.hashCode(), Expression.plus(
                Expression.plus(Expression.number(3.0), Expression.number(4.0)),
                Expression.number(5.0)).hashCode());
    }

    @Test
    public void testTimesToStringAndEquality() {
        Expression p1 = Expression.times(Expression.number(2), Expression.variable("xy"));
        Expression p2 = Expression.times(Expression.number(2.0), Expression.variable("xy"));
        Expression pSwapped = Expression.times(Expression.variable("xy"), Expression.number(2));

        assertEquals("(2.0 * xy)", p1.toString());
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
        assertNotEquals(p1, pSwapped);
    }
}