import java.util.Objects;

public enum TriValue2 {
    TRUE, FALSE, UNKNOWN;

    public static TriValue2 fromBoolean(boolean b) {
        return b ? TRUE : FALSE;
    }

    public TriValue2 and(TriValue2 other) {
        if (this == FALSE || other == FALSE) return FALSE;
        if (this == UNKNOWN || other == UNKNOWN) return UNKNOWN;
        return TRUE;
    }

    public TriValue2 or(TriValue2 other) {
        if (this == TRUE || other == TRUE) return TRUE;
        if (this == UNKNOWN || other == UNKNOWN) return UNKNOWN;
        return FALSE;
    }

    public TriValue2 not() {
        if (this == TRUE) return FALSE;
        if (this == FALSE) return TRUE;
        return UNKNOWN;
    }

    public TriValue2 implies(TriValue2 other) {
        if (this == FALSE) return TRUE;
        if (other == TRUE) return TRUE;
        if (this == TRUE && other == FALSE) return FALSE;
        return UNKNOWN;
    }

    public static TriValue2 evaluateRelation(Object left, Object right, String op) {
        if (left == null || right == null) {
            return UNKNOWN;
        }

        // Ensure consistent types for comparison
        Integer leftInt = left instanceof Integer ? (Integer) left : null;
        Integer rightInt = right instanceof Integer ? (Integer) right : null;

        boolean result;
        switch (op) {
            case "==":
                result = Objects.equals(left, right);
                break;
            case "!=":
                result = !Objects.equals(left, right);
                break;
            case ">":
                if (leftInt == null || rightInt == null) return UNKNOWN;
                result = leftInt > rightInt;
                break;
            case "<":
                if (leftInt == null || rightInt == null) return UNKNOWN;
                result = leftInt < rightInt;
                break;
            default:
                return UNKNOWN;
        }
        return fromBoolean(result);
    }
}
