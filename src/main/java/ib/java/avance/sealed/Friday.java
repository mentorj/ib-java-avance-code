package ib.java.avance.sealed;

public final class Friday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Saturday();
    }
}
