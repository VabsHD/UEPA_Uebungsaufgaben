package eidip.uepa.a2;

public class Seal extends Animal implements Feedable {
    private final int weight;

    public Seal(String name, int age, int weight) {
        super(name, age);
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String sound() {
        return "Ow ow";
    }

    @Override
    public int foodPerDay() {
        return weight / 10;
    }
}
