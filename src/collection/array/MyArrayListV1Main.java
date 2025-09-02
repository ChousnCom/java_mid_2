package collection.array;

public class MyArrayListV1Main {
    public static void main(String[] args) {
        MyArrayListV1 myList = new MyArrayListV1();

        System.out.println("===데이터 추가하기===");
        myList.add(1);
        System.out.println(myList);
        myList.add("a");
        System.out.println(myList);
        myList.add("b");
        System.out.println(myList);
        myList.add("c");
        System.out.println(myList);

        System.out.println("====기능 사용하기===");
        System.out.println("myList.size() = " + myList.size());
        System.out.println("myList.get(0) = " + myList.get(0));
        System.out.println("myList.indexOf(\"c\") = " + myList.indexOf("c"));
        System.out.println("myList.set(1,\"Z\") = " + myList.set(1,"Z"));
        System.out.println(myList);

        System.out.println("===범위 초과 ====");
        myList.add("hello");
        System.out.println(myList);

        //범위 초과 -> capacity가 늘어나지 않는다면 예외 발생.
        myList.add("e");
        System.out.println(myList);


    }
}
