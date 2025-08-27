package generic.ex1;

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

//현재는 String과 Integer의 2 숫자를 생성하고 반환을 하는 코드를 만들었다.

//문제는 이후에는 더 다양한 타입을 담는 박스가 필요하다면? -> 각 타입별로 수십개의 클래스를 만들어야 할 것.

//Object클래스로 해결해보자.
