package generic.ex4;

import generic.animal.Animal;
import generic.animal.Cat;
import generic.animal.Dog;

public class MethodMain2 {
    public static void main(String[] args) {
        Dog dog = new Dog("개1",100);
        Cat cat = new Cat("고양이1",200);

        AnimalMethod.checkUp(dog);
        AnimalMethod.checkUp(cat);

        Animal result = AnimalMethod.bigger(dog,cat);
        System.out.println("result = " + result);
    }
}
