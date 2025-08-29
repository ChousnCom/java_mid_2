package generic.ex3;

import generic.animal.Cat;
import generic.animal.Dog;

public class AnimalHospitalMainV1 {
    public static void main(String[] args) {
        Dog dog = new Dog("바둑이" ,100);
        Cat cat = new Cat("나비", 30);

        AnimalHospitalV1 dogHospital = new AnimalHospitalV1();
        AnimalHospitalV1 catHospital = new AnimalHospitalV1();

        dogHospital.set(dog);
        dogHospital.checkUp();

        //문제 1. 개를 담는 병원에 고양이도 등록이 가능해짐
        //dogHospital.set(cat); //매개변수 체크 실패 : 의도하지 않은 타입을 넣을때도 컴파일 오류가 발생하지 않음.


        catHospital.set(cat);
        catHospital.checkUp();


        //문제 3. 개 타입을 반환 하려 할때는 명시적으로 개발자가 다운캐스팅을 해줘야 함.
        Dog biggerDog = (Dog) dogHospital.bigger(new Dog("멍멍이",300));
        System.out.println("biggerDog : " + biggerDog);

    }
}

//코드의 중복을 다형성을 통해 줄였으나 역시 문제가 발생.
// 다형성만을 도입한 것이므로 중복은 줄었으나, 타입 안정성이 떨어지게 됨.


