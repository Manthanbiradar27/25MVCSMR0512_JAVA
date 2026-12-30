package Week5;

class MeghanaDad {

    void laddu() {
        System.out.println("MeghanaDad won");
    }

}

class Meghana extends MeghanaDad {
    void laddu() {
        System.out.println("Meghana won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }
}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        MeghanDad obj1 = new MeghanDad();
        Meghana obj2 = new Meghana();

        MeghanaDad obj = new Meghana();
        obj.laddu();

        obj2.jumka();


    }
}

/*
 MeghanDad obj = new Meghan();
 reference         actual object
 */
