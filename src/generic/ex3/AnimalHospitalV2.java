package generic.ex3;

public class AnimalHospitalV2<T> {

    private T animal;

    public void set(T animal){
        this.animal = animal;
    }

    public void checkUp(){
        //T의 타입을 메서드를 정의하는 시점에는 알 수 없음 -> 순수 Object의 기능만 사용하게 됨.
        //여기서 의도한 바는 다형성을 통해 각 animal의 크기와 이름을 가지고 오려 했지만,
        // 메서드를 정의하는 시점에서는 명확하게 타입을 알 수 없기 때문에 => 관련 메서드를 호출 할 수 없음.
        animal.toString();
        animal.equals(null);
    }

    public T getBigger(T target){
        return null;
    }
}

// 문제는 제네릭 타입은 참조 관련 어떠한 타입이라도 다 들어올 수 있다는 점,
// 개발 의도는 Animal 클래스 관련 타입들만 들어오기 바라는데, 그외 다른 Integer,String 과 같은 다른 타입도 올 수 있다는 점.
// 그렇다면 해당 제네릭 타입에 Animal 관련 기능들 만 쓸 수 있도록 제약을 걸면 되지 않을까?
// 단순 제네릭만을 가지고는 해당 클래스에 대해 작성도 불가 할 뿐 아니라, 의도하지 않은 다른 타입들도 들어올 수 있게 됨.

