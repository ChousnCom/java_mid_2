package collection.array;

import java.util.Arrays;

public class ArrayMain1 {
    public static void main(String[] args) {
        int [] arr = new int[5];

        System.out.println("--- idx 입력 O(1) ----");
        arr[0] =1;
        arr[1]= 2;
        arr[2]= 3;
        System.out.println(Arrays.toString(arr));

        //인덱스 변경 O(1)
        System.out.println("---idx 변경 O(1)==");
        arr[2] = 10;
        System.out.println(Arrays.toString(arr));

        System.out.println("-----idx 조회 O(1)---");
        System.out.println("arr[2] = " + arr[2]);


        System.out.println("----배열 검색 : O(n) ----");
        System.out.println(Arrays.toString(arr));
        int value = 10;
        for(int i = 0; i<arr.length; i++){
            System.out.println("arr[" +i +"] = " + arr[i]);
            if(arr[i]==value){
                System.out.println("찾았음");
                break;
            }
        }
        System.out.println("value = " + value);
    }
}
//배열의 특징 자료를 찾을 때 인덱스를 사용하면 매우 빠르게 자료를 찾을 수 있음.
//인덱스를 통한 입력, 변경, 조회의 경우 한 번의 계산으로 자료의 위치를 찾을 수 있음.

