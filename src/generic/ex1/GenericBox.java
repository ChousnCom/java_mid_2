package generic.ex1;

public class GenericBox<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }
    public T get() {
        return value;
    }
}

//T == 타입

// <>를 사용한 클래스를 제네릭 클래스라 함.
// 제네릭 클래스를 사용할 때는 Integer, String 과 같은 타입을 미리 정의해두지 않음.
// 대신에 <T> 와 같이 선언하면 제네릭 클래스가 되며 여기서 T를 타입 매개변수라 지칭.
// 이 타입 매개변수는 이후 Integer,String 과 같은 타입으로 변할 수 있음.
// 클래스 내부에 T 타입이 필요한 곳에 T value를 미리 적어두면 됨.

