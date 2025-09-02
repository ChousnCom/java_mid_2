package collection.link;

public class MyLinkedListV3Main {
    public static void main(String[] args) {
        MyLinkedListV3<String> strList = new MyLinkedListV3<>();
        System.out.println("<String> 데이터 추가하기");
        strList.add("a");
        strList.add("b");
        strList.add("c");
        //Integer 타입 추가하기
       // strList.add(5);  -> 컴파일 오류

        String string = strList.get(0);
        System.out.println("string = " + string);

        //IntegerType 추가하기
        MyLinkedListV3<Integer> intList = new MyLinkedListV3<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);
        Integer integer = intList.get(0);
        System.out.println("integer = " + integer);
    }
}
