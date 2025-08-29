package generic.ex3;

import generic.animal.Cat;
import generic.animal.Dog;

public class AnimalHospital {
    public static void main(String[] args) {
        Dog dog = new Dog("바둑이",100);
        Cat cat = new Cat("나비",30);

        DogHospital dogHospital = new DogHospital();
        CatHospital catHospital = new CatHospital();

        dogHospital.set(dog);
        catHospital.set(cat);

        dogHospital.checkUp();
        catHospital.checkUp();

        Dog biggerDog = dogHospital.bigger(new Dog("진돗개",300));
        
        dogHospital.set(biggerDog);
        System.out.println("biggerDog = " + biggerDog);
    }
}
