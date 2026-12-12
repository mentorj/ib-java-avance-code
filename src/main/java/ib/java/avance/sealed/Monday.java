package ib.java.avance.sealed;

public final class Monday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Tuesday();
    }
}
