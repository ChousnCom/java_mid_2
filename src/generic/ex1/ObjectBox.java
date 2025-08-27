package generic.ex1;

public class ObjectBox {
    private Object value;

    public void set(Object oValue){
        this.value = oValue;
    }

    public Object get(){
        return this.value;
    }
}
