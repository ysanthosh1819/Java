class animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class Methodoverride {
    public static void main(String[] args) {
        animal animalref = new Dog();
        animalref.sound();
    }
}