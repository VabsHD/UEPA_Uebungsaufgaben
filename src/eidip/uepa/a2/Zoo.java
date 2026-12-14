package eidip.uepa.a2;

public class Zoo {

    public static int totalFood(Feedable[] animals) {
        int sum = 0;
        for (Feedable f : animals) {
            sum += f.foodPerDay();   // dynamische Bindung: Penguin- bzw. Seal-Version
        }
        return sum;
    }

    public static String concert(Animal[] animals) {
        String result = "";
        for (int i = 0; i < animals.length; i++) {
            if (i > 0) {
                result += " - ";
            }
            result += animals[i].sound();
        }
        return result;
    }
}
