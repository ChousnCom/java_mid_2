# -제네릭-
### 제네릭을 왜 사용하는가?
```java
public class IntegerBox {
    private Integer value;

    public void set(Integer value) {
        this.value = value;
    }
    public Integer get() {
        return value;
    }
}

public class StringBox {
    private String value;

    public void set(String value){
        this.value = value;
    }

    public String get(){
        return this.value;
    }
}

public class BoxMain1 {
    public static void main(String[] args) {
        IntegerBox box = new IntegerBox();
        box.set(10);
        Integer intValue = box.get(); //오토 박싱
        System.out.println("int " + intValue);

        StringBox stringBox = new StringBox();
        stringBox.set("hello");
        String str = stringBox.get();
        System.out.println("String " + str);
    }
}
```
#### 각 타입의 변수를 담을 수 있는 박스 클래스를 하나 만들고 메인에서 실행 시킨 결과 이다.
#### 변수를 담을 박스가 몇개 되지 않는다면 상관 없으나 다양한 타입을 담아야하는 박스클래스를 만들려면?
#### 아마 수십개의 클래스가 나올 것이다. 해당 클래스는 타입 안정성은 보장을 하나, 코드의 중복이 일어나게 된다.
#### 해당 코드의 중복을 해결 하기 위해서 Object 클래스를 활용하여 중복을 줄여보자.

```java
public class ObjectBox {
    private Object value;

    public void set(Object oValue){
        this.value = oValue;
    }

    public Object get(){
        return this.value;
    }
}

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
```
#### Object 클래스를 활용하여 코드의 중복을 해소했다. 이제 필요한 타입을 담는 박스가 필요하다면, 별도의 클래스 생성 없이 다운캐스팅을 통해 구현 할 수 있을것이다.
#### 그러나 해당 코드의 문제는 바로 타입 안정성이다. 메인의 3번째를 보면 의도와는 달리 integer 값만 담기길 원하는 박스에 String 타입을 담게 된다.
#### integer->String 으로의 캐스팅을 시도하고 있는 셈이다, 컴파일 시점에서는 해당 타입의 문제를 잡지 못함.
#### 매개변수 타입 조차 Object 클래스 이므로, 어떤 값도 다 담을 수 있기 때문에 자바 입장에서는 전혀 문제가 되지 않지만, 해당 값을 꺼낼때 문제가 발생하게 된다.
#### 결과적으로 해당 코드는 중복은 해소하였지만 타입 안정성 때문에 결국 재사용도 불가능하다.

# -제네릭 도입-
```java
public class GenericBox<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }
    public T get() {
        return value;
    }
}public class BoxMain3 {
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
```
#### <> 다이아몬드 를 사용한 클래스를 제네릭 클래스라 지칭
#### 제네릭 클래스를 사용할때에는 타입을 미리 결정하지 않음
#### 대신에  <T> 와 같이 선언하면 제네릭 클래스가 되며, 여기서 T를 타입 매개변수라 지칭, 후에 해당 매개변수는 Integer,String과 같이 변할 수 있음
#### 클래스 내부에 T타입이 필요한 곳에 T value 와 같이 타입 매개변수를 적어두면 됨.

#### 제네릭을 도입함으로써 타입 안정성과, 코드의 재사용이 가능해짐.
#### 제네릭을 도입하고 생성할때 생성 시점에서 타입이 정해짐.
#### 제네릭을 도입한다 해서 실제로 해당 타입의 클래스가 어딘가에 만들어지는 것이 아닌 컴파일러가 우리가 입력한 타입 정보를 기반으로 컴파일 과정에서 타입 정보를 반영.
#### 참고로 선언부에 타입을 정의하면 생성시점에서는 개발자가 따로 타입을 명시하지 않아도 컴파일러가 타입을 추론할 수 있음 -> 타입 추론 가능.
```java
GenericBox<Double> doubleBox = new GenericBox<>(); //타입 추론
```
# -제네릭 명명 관례-

#### E - Element
#### K - Key
#### N - Number
#### T - Type
#### V - Value
#### S,U,V etc. -> 2nd, 3d, 4th types

#### 제네릭 타입의 인자로 기본형은 사용불가하고, 대신에 래퍼 클래스를 사용해야 함.

# -타입 매개변수 상한-
```java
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
```
#### 다음과 같은 코드를 보자. 타입 매개변수를 상한을 두지 않고 해당 순수 제네릭 만으로 구현을 하려 했으나,
#### Animal 에 대한 메서드에 접근이 불가 했음 -> 메서드 작성 시점에서 T 는 어떤 타입인지 정의되지 않았기 때문.
#### 따라서 해당 문제를 -> <T extends Animal> 과 같이 타입 매개변수에 Animal이라는 상한을 두어
#### Animal과 그 하위의 자식들의 타입만 접근 가능하도록 제약을 걺.
#### 그 결과 타입 안정성과 코드의 재사용이 가능하게 됨.

### 와일드 카드 <?> 키워드로 모든 타입이 올 수 있으나, 일반적인 메서드에 사용가능하며 단순히 매개변수로 제네릭 타입을 받는 것. 상한 및 하한 지정 가능.






