package eidip.uepa.a3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
        int sum = 0;
        for (Weather w : days) {
            sum += w.penguinMood();
        }
        return sum;
    }

    /** Wie oft kam welches Wetter vor? Nur Wetter, das mindestens einmal vorkam. */
    public Map<Weather, Integer> count() {
        Map<Weather, Integer> result = new HashMap<>();
        for (Weather w : days) {
            result.put(w, result.getOrDefault(w, 0) + 1);
        }
        return result;
    }

    /**
     * Häufigstes Wetter. Bei Gleichstand das, das in der Enum-Reihenfolge zuerst kommt.
     * Leeres Log -> null.
     */
    public Weather mostFrequent() {
        Map<Weather, Integer> counts = count();
        Weather best = null;
        int bestCount = 0;
        for (Weather w : Weather.values()) {           // Enum-Reihenfolge
            int c = counts.getOrDefault(w, 0);
            if (c > bestCount) {                       // > statt >= : bei Gleichstand bleibt der frühere
                best = w;
                bestCount = c;
            }
        }
        return best;
    }

    /** Entfernt alle Tage mit Wetter w. */
    public void removeAll(Weather w) {
        Iterator<Weather> it = days.iterator();
        while (it.hasNext()) {
            if (it.next() == w) {
                it.remove();
            }
        }
    }

    // Alternativen zu removeAll:
    // days.removeIf(d -> d == w);
    // for (int i = days.size() - 1; i >= 0; i--) { if (days.get(i) == w) days.remove(i); }
    //
    // FALSCH: for (Weather d : days) { if (d == w) days.remove(d); }
    //   -> ConcurrentModificationException (Liste während for-each verändert)
}
