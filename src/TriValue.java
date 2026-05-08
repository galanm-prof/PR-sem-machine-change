public enum TriValue {
    TRUE, FALSE, UNKNOWN;

    public TriValue and(TriValue other) {
        if (this == FALSE || other == FALSE) return FALSE;
        if (this == TRUE && other == TRUE) return TRUE;
        return UNKNOWN;
    }

    public TriValue or(TriValue other) {
        if (this == TRUE || other == TRUE) return TRUE;
        if (this == FALSE && other == FALSE) return FALSE;
        return UNKNOWN;
    }

    public TriValue not() {
        if (this == TRUE) return FALSE;
        if (this == FALSE) return TRUE;
        return UNKNOWN;
    }

    public TriValue implies(TriValue other) {
        if (this == FALSE) return TRUE;
        if (other == TRUE) return TRUE;
        if (this == TRUE && other == FALSE) return FALSE;
        return UNKNOWN;
    }
}
