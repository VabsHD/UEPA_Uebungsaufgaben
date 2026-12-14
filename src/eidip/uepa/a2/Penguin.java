package eidip.uepa.a2;

public class Penguin extends Animal implements Feedable {
    private final boolean emperor;

    public Penguin(String name, int age, boolean emperor) {
        super(name, age);
        this.emperor = emperor;
    }

    public boolean isEmperor() {
        return emperor;
    }

    @Override
    public String sound() {
        return "Noot noot";
    }

    @Override
    public int foodPerDay() {
        return emperor ? 6 : 3;
    }
}
