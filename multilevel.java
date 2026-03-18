class Animal{
    void eat(){
        System.out.println("This animal eats food");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("The dog barks");
    }
}
class Puppy extends Dog{
    void play(){
        System.out.println("The puppy is playing");
    }
}

public class multilevel {
    public static void main(String[] args){
        Puppy mypuppy= new Puppy();
        mypuppy.eat();
        mypuppy.bark();
        mypuppy.play();
    }
}
