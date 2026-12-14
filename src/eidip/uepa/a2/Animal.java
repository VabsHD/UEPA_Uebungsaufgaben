package eidip.uepa.a2;

public abstract class Animal {
    private final String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void birthday() {
        age++;
    }

    public abstract String sound();

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
