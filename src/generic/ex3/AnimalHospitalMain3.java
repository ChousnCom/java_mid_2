package generic.ex3;

import generic.animal.Cat;
import generic.animal.Dog;

public class AnimalHospitalMain3 {
    public static void main(String[] args) {
        Dog dog = new Dog("개1",100);
        Cat cat = new Cat("고양이1",30);

        AnimalHospitalV3<Dog> dogHospital = new  AnimalHospitalV3<>();
        AnimalHospitalV3<Cat> catHospital = new AnimalHospitalV3<>();
       // AnimalHospitalV3<Integer> 동물이 아닌 다른 타입은 선언 불가.

        //1. 개 추가
        dogHospital.set(dog);

        //1-1 개 병원에 고양이 추가 시도.
        //dogHospital.set(cat); -> 추가 불가함. -> dogHospital은 생성 시점에 Dog로 타입이 정해져있기 때문

        //1-2 개 현재 상태 반환
        dogHospital.checkUp();

        //2. 고양이 추가
        catHospital.set(cat);

        //2-1 고양이 병원에 개 추가해 보기
        //catHospital.set(dog); -> 역시 컴파일 오류

        //2-2 고양이 상태 출력
        catHospital.checkUp();

        //3. 더 큰 강아지 찾아보기
        Dog biggerDog = dogHospital.bigger(new Dog("강아지2",300));
        System.out.println("biggerDog : " + biggerDog );
    }
}

// -> 제네릭을 적절한 제약을 걸어 도입하여 타입의 안정성 뿐만 아니라 코드의 재사용 또한 가능함
// 또한 이전 클래스에서 문제였던 다형성을 도입할 시 개발자는 명시적으로 다운캐스팅할 필요도 제네릭의 적절한 제약을 걸어 도입하여
// 위험한 다운캐스팅의 필요도 사라짐
