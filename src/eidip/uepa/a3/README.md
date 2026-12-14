# A3 – Wetterstation: Enums, switch, Collections

Das Enum `Weather` (`SUN`, `RAIN`, `SNOW`, `STORM`) und das Grundgerüst von `WeatherLog` sind vorgegeben.
`WeatherLog` speichert für jeden Tag das Wetter in der Liste `days`.

1. **`Weather.penguinMood()`** – mit einem `switch` umsetzen:
   `SNOW` → 3, `RAIN` → 1, `SUN` → 0, `STORM` → -2
2. **`totalMood()`** – Summe von `penguinMood()` über alle Tage
3. **`count()`** – eine `Map`, die zu jedem Wetter speichert, wie oft es vorkam.
   Wetter, das nie vorkam, soll **nicht** als Schlüssel enthalten sein.
4. **`mostFrequent()`** – das häufigste Wetter. Bei Gleichstand gewinnt das Wetter, das im Enum **weiter vorne** steht
   (Tipp: `Weather.values()`). Bei leerem Log `null`.
5. **`removeAll(Weather w)`** – entfernt alle Tage mit Wetter `w` aus `days`.
   Achtung: Was passiert, wenn man in einer for-each-Schleife über `days` direkt `days.remove(...)` aufruft?

Zum Testen `Main` ausführen.
