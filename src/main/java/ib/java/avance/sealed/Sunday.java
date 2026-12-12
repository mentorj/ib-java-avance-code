package ib.java.avance.sealed;

public final class Sunday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Monday();
    }
}
