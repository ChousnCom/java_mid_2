package generic.ex1;

//숫자를 보관하고 꺼냄.
public class IntegerBox {
    private Integer value;

    public void set(Integer value) {
        this.value = value;
    }
    public Integer get() {
        return value;
    }
}
