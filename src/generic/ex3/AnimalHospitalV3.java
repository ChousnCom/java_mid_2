package generic.ex3;

import generic.animal.Animal;

public class AnimalHospitalV3 <T extends Animal>{
    private T animal;

    public void set(T animal) {
        this.animal = animal;
    }

    public void checkUp(){
        System.out.println("동물 이름 : " + animal.getName());
        System.out.println("동물 크기  :" + animal.getSize());
    }

    public T bigger(T target){
        return animal.getSize()>target.getSize()?animal:target;
    }
}

// <T extends Animal> -> 타입 매개변수 T를 Animal과 그 자식들만 받을 수 있도록 제약을 거는 것.
// 따라서 여기서 타입 매개변수의 최대 상한선은 Animal이 되겠음 -> 그 보다 더 상위 Object는 올 수가 없음.

