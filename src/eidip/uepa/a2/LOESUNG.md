# Lösung A2 – Theoriefragen

```java
Animal a = new Penguin("Pingu", 3, false);
```

1. **Statischer Typ** von `a`: `Animal` · **dynamischer Typ**: `Penguin`
2. `a.sound()` kompiliert und gibt `"Noot noot"` zurück: Der Compiler findet `sound()` in `Animal` (abstrakt), zur Laufzeit läuft die überschriebene Version aus `Penguin` (dynamische Bindung).
3. `a.foodPerDay()` kompiliert **nicht**: Der statische Typ `Animal` kennt `foodPerDay()` nicht, weil `Animal` das Interface `Feedable` nicht implementiert. Lösung: `((Feedable) a).foodPerDay()` oder vorher `if (a instanceof Feedable f) { f.foodPerDay(); }`.
4. `new Animal("X", 1)` kompiliert nicht, weil `Animal` abstrakt ist. Ein `Animal[]`-Array anlegen geht trotzdem (`new Animal[3]`), da dabei keine `Animal`-Objekte erzeugt werden.
5. `Feedable f = new Seal("Robbie", 5, 120); f.getName();` kompiliert nicht: Der statische Typ `Feedable` kennt nur `foodPerDay()`.
