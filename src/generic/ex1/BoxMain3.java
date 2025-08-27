package generic.ex1;

public class BoxMain3 {
    public static void main(String[] args) {
        GenericBox<Integer> integerBox = new GenericBox<Integer>(); //생성 시점에서 T의 타입 결정 여기서는 Integer로 결정.

        //Integer 값에 Integer 값을 담기.
        integerBox.set(200);
        Integer newValue = integerBox.get();
        System.out.println("integerValue = " + newValue);

        //IntegerBox에 다른 타입의 값 담기 시도
       // integerBox.set("hello world"); -> 문자열을 담으려 시도 그러나 타입이 불일치하다며 오류.

        //String 타입 담아보기
        GenericBox<String>stringBox = new GenericBox<String>();
        stringBox.set("Hello");
        String newString = stringBox.get();
        System.out.println("stringValue = " + newString);

        //String 타입에 integer값 담아보기
        //stringBox.set(200); // -> 타입 불일치 오류

        //다양한 값 담아보기 Double + 타입 추론 -> new 생성시 제네릭 타입 생략 가능.
        GenericBox<Double>doubleBox = new GenericBox<>();
        doubleBox.set(20.5);
        Double newDouble = doubleBox.get();
        System.out.println("doubleValue = " + newDouble);
    }
}
