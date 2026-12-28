public class Equivalence {
    @FunctionalInterface
    private interface Expression {
        boolean evaluate(boolean a, boolean b);
    }

    // Prints one row of a truth table: a, b, left, right, and whether they match.
    public static void check(boolean a, boolean b) {
        boolean left = a || b;   // first expression
        boolean right = !(!a && !b);  // second expression
        System.out.println(a + " " + b + " " + left + " " + right + " " + (left == right));
    }

    private static boolean check(boolean a, boolean b, Expression leftExpression, Expression rightExpression) {
        boolean left = leftExpression.evaluate(a, b);
        boolean right = rightExpression.evaluate(a, b);
        System.out.println(a + " " + b + " " + left + " " + right + " " + (left == right));
        return left == right;
    }

    private static void compare(String label, Expression leftExpression, Expression rightExpression) {
        System.out.println("\n" + label);
        boolean equivalent = true;
        boolean[] values = {true, false};

        for (boolean a : values) {
            for (boolean b : values) {
                equivalent &= check(a, b, leftExpression, rightExpression);
            }
        }

        System.out.println("Equivalent: " + equivalent);
    }

    public static void main(String[] args) {
        compare("!(a && b) vs !a || !b",
                (a, b) -> !(a && b),
                (a, b) -> !a || !b);

        compare("!(a && b) vs !a && !b",
                (a, b) -> !(a && b),
                (a, b) -> !a && !b);

        compare("!(a || b) vs !a && !b",
                (a, b) -> !(a || b),
                (a, b) -> !a && !b);

        compare("!(a && b) vs a != b",
                (a, b) -> !(a && b),
                (a, b) -> a != b);

        System.out.println("\nPrediction: a || b and !(!a && !b) will match in all four rows.");
        check(true, true);
        check(true, false);
        check(false, true);
        check(false, false);
    }
}
