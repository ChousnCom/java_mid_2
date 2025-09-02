package collection.link;

public class MyLinkedListV2Main {
    public static void main(String[] args) {
        MyLinkedListV2 list = new MyLinkedListV2();

        //리스트의 마지막에 추가
        list.add("a");
        list.add("b");
        list.add("c");
        System.out.println(list);

        //첫 번째 항목에 추가, 및 삭제
        System.out.println("첫 번째 항목에 추가하기");
        list.add(0,"d");
        System.out.println(list);

        System.out.println("첫 번째 요소 삭제하기");
        System.out.println(list.remove(0));
        System.out.println(list);

        //중간에 항목 추가 및 삭제
        System.out.println("중간 항목에 추가 및 삭제 하기");
        list.add(1,"e");
        System.out.println(list);
        System.out.println("list.remove(1) = " + list.remove(1));
        System.out.println(list);

    }
}
