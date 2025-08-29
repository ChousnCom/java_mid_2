package generic.ex4;

import generic.animal.Cat;
import generic.animal.Dog;

public class MethodMain3 {
    public static void main(String[] args) {
        Dog dog = new Dog("강아지1",100);
        Cat cat = new Cat("고양이1 ", 100);

        ComplexBox<Dog> dogBox = new ComplexBox<>();
        dogBox.set(dog);

        Cat returnCat = dogBox.printAndReturn(cat);
        System.out.println("returnCat = " + returnCat );

    }
}
