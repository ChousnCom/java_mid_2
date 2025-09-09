package collection.list.list;

import collection.list.MyArrayList;
import collection.list.MyLinkedList;
import collection.list.MyList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class JavaListPerformanceTest {
    public static void main(String[] args) {
        int size = 50_000;
        System.out.println("====MyArrayList 결과===");
        addFirst(new ArrayList<>(),size); // ArrayList 결과. -> 맨앞 요소 추가시 O(n)
        addMid(new ArrayList<>(),size); //요소를 찾는데 O(1), 찾고 미는데 O(n)
        ArrayList<Integer> arrayList = new ArrayList<>(); //조회용 데이터
        addLast(arrayList,size); //O(1) 찾는데 소요시간, 데이터 삽입 O(1)

        int loop = 10_000;
        System.out.println("---MyarrList 조회 --");
        getIndex(arrayList,loop,0); //첫 번째 위치 조회
        getIndex(arrayList,loop,size/2); //중간 위치 조회
        getIndex(arrayList,loop,size-1); //마지막 요소 조회.

        System.out.println("===ArrayList 검색===");
        search(arrayList,size,0);
        search(arrayList,size,size/2);
        search(arrayList,size,size-1);


        System.out.println("\n====MyLinkedList 결과===");
        addFirst(new LinkedList<>(),size); // O(1) 맨앞 요소 추가시 LinkedList 결과.
        addMid(new LinkedList<>(),size); // 요소를 찾기위해 O(n), 데이터 추가 O(1)
        List<Integer> linkedList = new LinkedList<>(); //조회용 데이터
        addLast(linkedList,size); //O(1) 찾는데 소요시간, 데이터 삽입 O(1)

        System.out.println("---MyLinkedList 조회 --");
        getIndex(linkedList,loop,0); //첫 번째 위치 조회
        getIndex(linkedList,loop,size/2); //중간 위치 조회
        getIndex(linkedList,loop,size-1); //마지막 요소 조회.

        System.out.println("===LinkedList 검색===");
        search(linkedList,size,0);
        search(linkedList,size,size/2);
        search(linkedList,size,size-1);





    }
    private static void addFirst(List<Integer> list, int size){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < size; i++){
            list.add(0,i);
        }
        long endTime =  System.currentTimeMillis();
        System.out.println("요소 맨앞에 추가 결과 -> size : " + size + " 수행 시간 : " + (endTime - startTime) + "ms");
    }

    private static void addMid(List<Integer> list, int size){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < size; i++){
            list.add(i/2,i); //대략 중간쯤 위치에 계속 대이터를 넣음
        }
        long endTime =  System.currentTimeMillis();
        System.out.println("중간 추가 결과 -> size : " + size + " 수행 시간 : " + (endTime - startTime) + "ms");
    }

    private static void addLast(List<Integer> list, int size){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i < size; i++){
            list.add(i);
        }
        long endTime =  System.currentTimeMillis();
        System.out.println("요소 맨뒤에 추가 결과 -> size : " + size + " 수행 시간 : " + (endTime - startTime) + "ms");
    }

    private static void getIndex(List<Integer> list, int loop, int index){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.get(index);
        }
        long endTime =  System.currentTimeMillis();
        System.out.println("index : " + index + " 반복 : " + loop + " 소요시간 : " + (endTime - startTime) + "ms");
    }

    private static void search(List<Integer> list, int loop, int findValue){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i<loop; i++){
            list.indexOf(findValue);
        }
        long endTime =  System.currentTimeMillis();
        System.out.println("findValue : " + findValue + " 반복 : " + loop + " 소요시간 : " + (endTime - startTime) + "ms");
    }

}
