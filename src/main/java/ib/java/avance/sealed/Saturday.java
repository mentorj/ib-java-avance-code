package ib.java.avance.sealed;

public final class Saturday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Sunday();
    }
}
