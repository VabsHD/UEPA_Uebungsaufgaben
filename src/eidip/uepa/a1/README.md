# A1 – Rekursion, Arrays, Strings

Implementiere die drei Methoden in `RecursionStrings`.

1. **`isPalindrome(String s)`** – liefert `true`, wenn `s` vorwärts und rückwärts gleich gelesen wird.
   Groß-/Kleinschreibung zählt (`"Anna"` ist **kein** Palindrom). Der leere String ist ein Palindrom.
   **Rekursiv, ohne Schleifen.**
2. **`max(int[] arr)`** – liefert das größte Element. Du darfst annehmen, dass `arr` mindestens ein Element hat.
   **Rekursiv, ohne Schleifen.** Tipp: Eine private Hilfsmethode mit einem zusätzlichen Index-Parameter ist erlaubt.
3. **`compress(String s)`** – Lauflängenkodierung: Jede Folge gleicher Zeichen wird durch das Zeichen und die Länge der Folge ersetzt.
   `"aaabcc"` → `"a3b1c2"`, `"abab"` → `"a1b1a1b1"`, `""` → `""`. Schleifen sind hier erlaubt.

Nützlich: `s.length()`, `s.charAt(i)`, `s.substring(von, bis)` (bis exklusiv), `Math.max(a, b)`.

Zum Testen `Main` ausführen.
