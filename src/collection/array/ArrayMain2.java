package collection.array;


import java.util.Arrays;

//배열에 데이터 삽입
public class ArrayMain2 {
    public static void main(String[] args) {
        int [] arr = new int[5];
        arr[0] = 1; // 첫 요소에 값 1 삽입
        arr[1] = 2; // 두 번째 요소에 값 2 삽입

        int newValue = 3; //새로 배열에 삽입 할 값.
        System.out.println("----원본 배열----");
        System.out.println(Arrays.toString(arr));
        System.out.println();

        //todo 1. 배열의 첫 요소에 값을 삽입하되, 기존의 값들은 유지한채 삽입
        System.out.println("---첫 번째 요소에 값 삽입하기->O(n).");
        addFirstIndex(arr, newValue);
        System.out.println(Arrays.toString(arr));
        System.out.println();
        //todo 2. 배열의 첫 요소가 아닌 다른 요소에 값을 삽입하기.
        System.out.println("--- 배열 특정 인덱스에 값 삽입하기 -> O(n)----");
        addAtIndex(arr,3,5);
        System.out.println(Arrays.toString(arr));
        System.out.println();


        ///todo 3. 배열의 마지막 요소에 값을 삽입하기.
        System.out.println("----마지막 요소에 값 삽입 결과 O(1) ---");
        addLastIndex(arr, newValue);
        System.out.println(Arrays.toString(arr));

    }
    public static void addLastIndex(int[]arr, int newValue){
         arr[arr.length-1] = newValue;
    }

    public static void addFirstIndex(int[]arr, int newValue){
        for(int i=arr.length-1;i>0;i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = newValue;

    }

    public static void addAtIndex(int[]arr, int index, int newValue) {
        for (int i = arr.length - 1; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = newValue;
    }

}
