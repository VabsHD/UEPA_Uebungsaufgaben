package eidip.uepa.a3;

public class Main {
    public static void main(String[] args) {
        IO.println(Weather.SNOW.penguinMood() + "  (erwartet: 3)");
        IO.println(Weather.STORM.penguinMood() + " (erwartet: -2)");

        WeatherLog log = new WeatherLog();
        IO.println(log.mostFrequent() + " (erwartet: null)");

        Weather[] week = {Weather.RAIN, Weather.SNOW, Weather.STORM, Weather.SNOW,
                          Weather.RAIN, Weather.SUN, Weather.STORM};
        for (Weather w : week) {
            log.add(w);
        }
        IO.println(log.totalMood() + "    (erwartet: 4)");
        IO.println(log.count().get(Weather.SNOW) + "    (erwartet: 2)");
        IO.println(log.count().get(Weather.SUN) + "    (erwartet: 1)");
        IO.println(log.mostFrequent() + " (erwartet: RAIN - Gleichstand RAIN/SNOW/STORM, RAIN kommt zuerst)");

        log.removeAll(Weather.STORM);
        IO.println(log.getDays() + " (erwartet: [RAIN, SNOW, SNOW, RAIN, SUN])");
        log.removeAll(Weather.RAIN);
        IO.println(log.mostFrequent() + " (erwartet: SNOW)");
        IO.println(log.count().containsKey(Weather.RAIN) + " (erwartet: false)");
    }
}
