package generic.ex5;

import generic.animal.Animal;

// 와일드카드는 제네릭 타입이나, 제네릭 메서드를 선언한느 것이 아님, 와일드 카드는 이미 만들어진 제네릭 타입을 활용할때 사용.


public class WildCardEx {

    //제네릭 메서드임
    //Dog -> 를 전달하면 메서드 호출 시점에 타입이 Dog로 추론 가능.
    static <T> void printGenericV1(Box<T> box){
        System.out.println("T  = " +box.get());
    }

    //와일드 카드 Box<Cat>, Box<Dog>, Box<Object> -> 모든 카입을 받을 수 있음. -> 이미 만들어진 제네릭 타입을 가져다 활용.
    //일반적인 메서드. ? == <? extends Object> 임.
    // ?만 사용해서 제한 없이 모든 타입을 다 받을 수 있는 와일드 카드 == 비제한 와일드 카드.
    static void printWildCardV1(Box<?> box){
        System.out.println("? = " + box.get());
    }

    static <T extends Animal> void printGenericV2(Box<T> box){
        T t = box.get();
        System.out.println("이름 = " + t.getName());
    }

    //와일드 카드 또한 상한선읃 지정 가능함.
    static void printWildCardV2(Box<? extends Animal> box ){
        Animal animal = box.get();
        System.out.println("이름 = " + animal.getName());
    }

    static <T extends Animal> T printAndReturnGeneric(Box<T> box){
        T t = box.get();
        System.out.println("이름 = " + t.getName());
        return t;
    }

    static Animal printAndReturnWildCard(Box<? extends Animal> box){
        Animal animal = box.get();
        System.out.println("이름 = " + animal.getName());
        return animal;
    }
}


//와일드카드 vs 제네릭 메서드?
// 제네릭 메서드는 메서드 호출시점에 타입 추론이 이뤄져 특정 시점에 타입 매개변수에 타입 인자를 전달해서 타입을 결정. -> 복잡
// 반면 와일드 카드는 일반적인 메서드에 적용 가능 -> 단순히 매개변수로 제네릭 타입을 받을 수 있는 것 뿌니.
// 제네릭 메서드 처럼 타입을 결정하거나 복잡하게 작동하지 않고. 단순히 일반 메서드에 제네릭 타입을 받을 수 있는 매개변수가 하나 있는 것 뿐
// 제네릭 타입이나 제네릭 메서드를 정의하는게 꼭 필요한 상황이 아니라면,  단순한 와일드 카드 사용을 권장ㄴ.