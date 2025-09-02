package collection.array;

import java.util.Arrays;

public class MyArrayListV2 {
    private static final int DEFAULT_CAPACITY = 5;

    private Object [] elementData;
    private int size = 0;


    //기본 생성자를 통한 자료구조 생성시 기본값  => 10,
    public MyArrayListV2() {
        elementData = new Object[DEFAULT_CAPACITY];
    }


    //사용자 지정시 사용자가 입력한 용량을 입력 받음
    public MyArrayListV2(int initialCapacity){
        elementData = new Object[initialCapacity];
    }


    //리스트의 크기 반환하기
    public int size(){
        return size;
    }


    //데이터 삽입 데이터 삽입시 리스트의 크기도 증가
    public void add(Object e){
        if(size == elementData.length){
            grow();
        }
        elementData[size++] = e;
    }

    private void grow(){
        int oldCapacity = elementData.length;
        int newCapacity = oldCapacity*2;
        elementData = Arrays.copyOf(elementData, newCapacity);
    }


    //특정위치에 해당하는 인덱스 가져오기
    public Object get(int index){
        return elementData[index];
    }

    //특정 위치의 데이터를 변경하기.
    public Object set(int index, Object e){
        Object oldValue = get(index);
        elementData[index] = e;
        return oldValue;
    }

    public int indexOf(Object o){
        for(int i = 0; i < size; i++){
            if(o.equals(elementData[i])){
                return i;
            }
        }
        return -1;
    }

    @Override
   public String toString(){
        return Arrays.toString(Arrays.copyOf(elementData, size)) + "size = " + size
                +", capacity = " + elementData.length;
    }
}
