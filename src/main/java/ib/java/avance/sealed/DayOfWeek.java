package ib.java.avance.sealed;

public abstract sealed interface DayOfWeek
        permits Monday,Tuesday,Wednesday,Thursday,
        Friday,Saturday,Sunday {
    public default DayOfWeek firstDayOfWeek(){
        return new Monday();
    }
    public abstract DayOfWeek nextDay();
}
