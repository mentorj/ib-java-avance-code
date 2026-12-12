package ib.java.avance.sealed;

public final class Tuesday implements DayOfWeek{
    @Override
    public DayOfWeek nextDay() {
        return new Wednesday();
    }
}
