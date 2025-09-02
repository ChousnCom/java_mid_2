package collection.array;

public class MyArrayListMainV4 {
    public static void main(String[] args) {
        MyArrayListV4<String> stringList = new  MyArrayListV4<>();

        stringList.add("a");
        stringList.add("b");
        stringList.add("c");
        stringList.add("d");
        String res = stringList.get(0);
        System.out.println("res = " + res);

        MyArrayListV4<Integer> intList = new MyArrayListV4<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);
        Integer result = intList.get(0);
        System.out.println("result = " + result);


    }
}
