package generic.ex4;

public class MethodMain1 {
    public static void main(String[] args) {
        Integer value = 10;

        //오브젝트 메서드에 인자 전달
        GenericMethod.objectMethod(value);

        //타입 인자 명시적 전달하기
        Integer result = GenericMethod.<Integer>genericMethod(value);
        Integer integerValue = GenericMethod.<Integer>numberMethod(10);
        Double doubleValue = GenericMethod.<Double>numberMethod(20.0);

        Integer result2 = GenericMethod.genericMethod(value); // 타입 추론
        String str = GenericMethod.genericMethod("hello"); //타입 추론



    }
}
//제네릭 메서드는 실제 메서드르 호출하는 시점에서 타입이 정해짐
