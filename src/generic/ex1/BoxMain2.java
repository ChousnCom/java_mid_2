package generic.ex1;

public class BoxMain2 {
    public static void main(String[] args) {
        ObjectBox integerBox = new ObjectBox();
        integerBox.set(10);
        Integer intValue = (Integer) integerBox.get();
        System.out.println("int value : " + intValue);

        ObjectBox stringBox = new ObjectBox();
        stringBox.set("Hello");
        String str = (String) stringBox.get();
        System.out.println("String value : " + stringBox.get());
        System.out.println("str = " + str);

        //잘못된 타입의 인수 전달시
        integerBox.set("문자 100");
        Integer integer = (Integer) integerBox.get(); // 예외 터짐
        System.out.println("int value : " + integer);
    }
}

// 모든 클래스인 최상위 클래스를 가지고 다형성을 활용해 해당 문제를 해결해 보았음 그러나 문제가 잔존함.
// 문제 1. - 반환 타입의 문제
// 결국 해당 메서들의 반환 타입은 Object임 따라사 각 타입에 값을 담을 때마다 개발자가 직접 명시적으로 다운캐스팅 해줘야 함.

// 문제 2. - 잘못된 인수의 전달.
// 개발자와의 의도와는 다르게 integerBox에는 Integer와 같이 숫자 타입만 입력되기를 기대 하였으나.
// 의도와는 다른 문자열이 들어오게 됨. 매개변수도 Object로 받아냈기 때문에 이렇게 문자열을 입력해도 아무런 문제가 발생하지 않으나.
// 값을 꺼내는 시점에서 예외가 발생.

//정리
//다형성을 활용한 덕에 코드의 중복을 제거하고 기존 코드를 재사용 할 수 있게 됨.
// 그러나 실수로 원하지 않는 타입이 들어 갈 수 있는 타입 안전성 문제와, 반환시점에도 원하는 타입을 정확하게 받을 수 없고, 위험한 다운캐스팅을 시도해야 함.
// 결과적으로 중복은 줄었으나 타입의 안정성이 떨어짐 -> 제약이 부족. 결국 해당 코드도 코드의 재사용과 타입의 안정성 때문에 적절하게 이용하는 것이 불가.

