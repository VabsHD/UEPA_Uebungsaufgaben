# A2 – Pinguin-Zoo: Vererbung, Interfaces, Polymorphie

Lege im Package `eidip.uepa.a2` die folgenden Typen an.

- **Interface `Feedable`**
  - `int foodPerDay()`
- **Abstrakte Klasse `Animal`**
  - Attribute: `private final String name`, `private int age`
  - Konstruktor `Animal(String name, int age)`
  - `getName()`, `getAge()`, `void birthday()`, `abstract String sound()`, `toString()`
- **Klasse `Penguin`**: erbt von `Animal`, implementiert `Feedable`
  - Attribut: `private final boolean emperor`
  - Konstruktor `Penguin(String name, int age, boolean emperor)`
  - `isEmperor()`
- **Klasse `Seal`**: erbt von `Animal`, implementiert `Feedable`
  - Attribut: `private final int weight`
  - Konstruktor `Seal(String name, int age, int weight)`
  - `getWeight()`

**Verhalten:**

| Methode | Animal | Penguin | Seal |
|---|---|---|---|
| `birthday()` | erhöht `age` um 1 | geerbt | geerbt |
| `toString()` | `"Pingu (3)"`, also Name + Alter in Klammern | geerbt | geerbt |
| `sound()` | abstrakt | `"Noot noot"` | `"Ow ow"` |
| `foodPerDay()` | – | Kaiserpinguin 6, sonst 3 | `weight / 10` (ganzzahlig) |

Außerdem eine Klasse **`Zoo`** mit zwei statischen Methoden:

- `static int totalFood(Feedable[] animals)` – Summe von `foodPerDay()` über alle Elemente
- `static String concert(Animal[] animals)` – alle `sound()`s mit `" - "` verbunden, z. B. `"Noot noot - Ow ow"`. Leeres Array → `""`.

Zum Testen in `Main` die Kommentarzeilen `/* START` und `END */` entfernen und ausführen.

## Theoriefragen (ohne Ausprobieren beantworten!)

```java
Animal a = new Penguin("Pingu", 3, false);
```

1. Was ist der statische und was der dynamische Typ von `a`?
2. Kompiliert `a.sound()`? Wenn ja: Was wird zurückgegeben und warum?
3. Kompiliert `a.foodPerDay()`? Wenn nein: Wie kommt man trotzdem an den Wert?
4. Kompiliert `new Animal("X", 1)`? Und `new Animal[3]`?
5. Kompiliert `Feedable f = new Seal("Robbie", 5, 120); f.getName();`?
