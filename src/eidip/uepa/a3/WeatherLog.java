package eidip.uepa.a3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeatherLog {
    private final List<Weather> days = new ArrayList<>();

    public void add(Weather w) {
        days.add(w);
    }

    public List<Weather> getDays() {
        return days;
    }

    /** Summe von penguinMood() über alle Tage. */
    public int totalMood() {
        // TODO
        return 0;
    }

    /** Wie oft kam welches Wetter vor? Nur Wetter, das mindestens einmal vorkam. */
    public Map<Weather, Integer> count() {
        // TODO
        return new HashMap<>();
    }

    /**
     * Häufigstes Wetter. Bei Gleichstand das, das in der Enum-Reihenfolge zuerst kommt.
     * Leeres Log -> null.
     */
    public Weather mostFrequent() {
        // TODO
        return null;
    }

    /** Entfernt alle Tage mit Wetter w. */
    public void removeAll(Weather w) {
        // TODO
    }
}
