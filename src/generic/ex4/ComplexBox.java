package generic.ex4;

import generic.animal.Animal;

public class ComplexBox<T extends Animal> {
    private T animal;

    public void set(T animal){
        this.animal = animal;
    }

    public <Z> Z printAndReturn(Z z){
        System.out.println("animal.className : " + animal.getClass().getName());
        System.out.println("z.className : " + z.getClass().getName());
        return z;
    }
}

//제네릭 타입보다는 제네릭 메서드가 더 높은 우선순위를 가짐.
// 여기서 적용된 제네릭 메서드의 타입 매개변수는 상한이 없음 -> 따라서 objectf로 취급됨
// 따라소 t.getName() 과 같은 메서드를 호출 불가
// 그리고 참고로 프로그래밍에서 이렇게 모호한 것은 좋지 ㅇ낳음.
// 둘의 이름이 겹치게 된다면 하나는 다른 이름으로 변경 해주는게 좋음 .
