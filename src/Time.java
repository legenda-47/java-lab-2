public class Time {
    private static final int SECONDS_IN_DAY = 24 * 60 * 60;

    private final int secondsSinceMidnight;

    public Time(int seconds) {
        this(seconds, 0);
    }

    public Time(int hours, int minutes, int seconds) {
        this(hours * 3600 + minutes * 60 + seconds, 0);
    }

    private Time(int totalSeconds, int ignored) {
        this.secondsSinceMidnight = Math.floorMod(totalSeconds, SECONDS_IN_DAY);
    }

    public int getSecondsSinceMidnight() {
        return secondsSinceMidnight;
    }

    public int getHour() {
        return secondsSinceMidnight / 3600;
    }

    public int getMinutesFromHourStart() {
        return (secondsSinceMidnight % 3600) / 60;
    }

    public int getSecondsFromMinuteStart() {
        return secondsSinceMidnight % 60;
    }

    @Override
    public String toString() {
        return String.format(
                "%d:%02d:%02d",
                getHour(),
                getMinutesFromHourStart(),
                getSecondsFromMinuteStart()
        );
    }
}