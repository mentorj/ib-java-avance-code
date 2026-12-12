package ib.java.avance.sealed;

public final class Wednesday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Thursday();
    }
}
