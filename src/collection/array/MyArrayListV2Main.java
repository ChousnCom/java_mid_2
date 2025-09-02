package collection.array;

public class MyArrayListV2Main {
    public static void main(String[] args) {
        MyArrayListV2 myList = new MyArrayListV2();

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

        //범위 초과 -> capacity가 늘어나지 않는다면 예외 발생
        //리팩토링 -> 기존 배열의 용량이 다 찼다면 2배 늘리고 배열 복사.
        myList.add("e");
        System.out.println(myList);


    }
}
