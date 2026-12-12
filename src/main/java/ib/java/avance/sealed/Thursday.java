package ib.java.avance.sealed;

public final class Thursday implements DayOfWeek {
    @Override
    public DayOfWeek nextDay() {
        return new Friday();
    }
}
