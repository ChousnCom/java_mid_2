package collection.list;

import java.util.Arrays;

public class MyArrayList<E> implements MyList<E>{
    private static final int DEFAULT_CAPACITY = 5;
    private Object [] elementData;
    private int size=0;

    public MyArrayList(){
        this(DEFAULT_CAPACITY);
    }
    public MyArrayList(int capacity){
        this.elementData = new Object[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void add(E e) {
        if(size == elementData.length){
            grow();
        }
        elementData[size]=e;
        size++;
    }

    @Override
    public void add(int index, E e) {
        if(size == elementData.length){
            grow();
        }
        shiftRight(index);
        elementData[index]=e;
        size++;

    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        return (E) elementData[index];
    }

    @Override
    public E remove(int index) {
        E oldValue = get(index);
        shiftLeft(index);
        size--;
        elementData[index]=null;
        return oldValue;
    }

    @Override
    public E set(int index, E element) {
        E oldValue = get(index);
        elementData[index] = element;
        return oldValue;
    }

    @Override
    public int indexOf(E o) {
       for(int i=0;i<size;i++){
           if(o.equals(elementData[i])){
               return i;
            }
       }
        return -1;
    }

    private void grow(){
        int oldSize = elementData.length;
        int newSize = oldSize*2;
        elementData = Arrays.copyOf(elementData, newSize);
    }

    //특정 인덱스에 값을 추가할때 필요한 메서드
    private void shiftRight(int index){
        for(int i = size; i>index; i--){
            elementData[i]=elementData[i-1];
        }
    }

    //특정 인덱스에 값을 제거시 필요한 메서드
    private void shiftLeft(int index){
        for(int i = index; i<size-1; i++){
            elementData[i]=elementData[i+1];
        }
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elementData, size)) + " size=" +
                size + ", capacity=" + elementData.length;
    }
}


