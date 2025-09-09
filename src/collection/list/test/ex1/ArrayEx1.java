package collection.list.test.ex1;

import java.util.ArrayList;
import java.util.List;

//다음 코드를 배열리스트를 사용보자
public class ArrayEx1 {
//    public static void main(String[] args) {
//        int[] students = {90,89,70,60,50};
//
//        int total = 0;
//        for(int i =0; i<students.length;i++){
//            total += students[i];
//        }
//        double average = total / students.length;
//        System.out.println("total = " + total);
//        System.out.println("average = " + average);
//    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(90);
        list.add(80);
        list.add(70);
        list.add(60);
        list.add(50);
        int total = 0;
        for (Integer integer : list) {
            total += integer;
        }
        double average = (double)total/list.size();
        System.out.println("total = " + total);
        System.out.println("average = " + average);
    }
}
