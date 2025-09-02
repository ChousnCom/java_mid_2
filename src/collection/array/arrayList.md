# -자료구조-
#### 배열과 같이 여러 데이터(자료)를 구조화해서 다루는 것을 자료 구조라 지칭.

#### 자바는 배열 뿐만 아니라, 컬렉션 프레임워크라는 이름으로 다양한 자료 구조를 제공.
#### 이러한 자료구조를 설명하기 전 자료 구조의 가장 기본이 되는 배열의 특징을 살펴 보자.

```java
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
```
#### 해당 코드로 봤을 때 배열의 특징은
#### -> 배열에서 자료를 찾을 때 인덱스를 사용하면 매우 빠르게 자료를 찾을 수 있음
#### -> 인덱스를 통한 입력, 변경, 조회의 경우 한번의 계산으로 자료의 위치를 찾을 수 있음.

#### 예를 들어보자. 단순하게 arr[2] 에 위치한 자료를 찾는다고 가정 해보면 배열은 메모리상에 순서댈 붙어 존재
#### int 자료형은 4바이트를 차지하게 되는데 배열의 시작 위치에서 인덱스 위치*인덱스 번호를 해주면 원하는 메모리 위치를 바로 찾기가 가능해짐
#### 따라서 배열의 경우 인덱스를 이용하게 되면 매우 효율적으로 자료의 위치를 찾을 수 있음.

### - 배열의 검색-
#### 배열의 검색 : 배열에 들어있는 데이터를 찾으러면 데이터를 시작 위치에서 하나씩 반복을 돌면서 비교하는 수 밖에 없음
#### 위 코드의 경우에는 순차 탐색 즉, 배열의 인덱스만큼 한번씩 값을 다 비교 해가면서 탐색을 해야함
#### 배열의 순차 검색은 결국 배열에 들어 있는 데이터의 크기만큼 연산이 필요함. 배열의 크기가 n 이라면 n번의 연산이 필요해짐.

# -빅오 표기법 -

#### O(1) -> 상수 시간 : 입력 데이터의 크기 상관 없이 알고리즘의 실행 시간이 일정.
#### -> ex). 배열에서 인덱스를 사용하는 경우.

#### O(logn) -> 로그 시간 : 알고리즘의 실행 시간이 데이터 크기의 로그이 비례하여 증가.
#### -> ex). 이진 탐색

#### O(n) -> 선형 시간 : 알고리즘의 실행 시간이 입력 데이터의 크기에 비례하여 증가.
#### -> ex). 배열의 검색, 배열의 모든 요소를 순회하게 될 경우.

#### O(nlogn) -> 선형 로그 시간 : 기타 많은 효율적인 정렬 알고리즘들이 적용

#### O(n*n) -> 제곱 시간 : 알고리즘의 실행 시간이 입력 데이터의 크기의 제곱에 비례하여 증가.


#### 최적의 경우 : 상수 시간에 해당
#### 최악의 경우 : 적어도 해당 코드에서는 O(n)이 될것.
#### 평균의 경우 : 평균적으로는 보통 중간쯤에서 데이터를 발견하게 되나, 그래도 O(n)으로 표기

#### 해당 코드에서의 복잡도 정리
#### -> 단순 인덱스 사용 및 인덱스 탐색 : O(1);
#### -> 배열의 순차 검색 : O(n)

### -> 따라서 배열에서는 인덱스를 활용 할 수 있다면 최대한 활용하는 것이 좋음.

### 배열의 인덱스를 이용한 값 삽입시 복잡도.
```java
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
```
#### 배열의 한계
#### 배열은 가장 기본적인 자료 구조로 인덱스와 함께 사용될때 최고의 효율이 나오지만,
#### 배열의 크기를 생성하는 시점에 미리 정해야함 --> 처음 부터 배열의 길이가 정적으로 정해져 있어서 인원이 추가 될때 마다 동적으로 할당하지 못함
#### 그렇다면 동적으로 언제든지 길이를 늘리고 줄일 수 있는 자료 구조가 있다면 편리 할것 --> List

## - ArrayList(배열 리스트 간단 구현)
```java
public class MyArrayListV4<E> {
    private static final int DEFAULT_CAPACITY = 5;

    private Object [] elementData;
    private int size = 0;


    //기본 생성자를 통한 자료구조 생성시 기본값  => 10,
    public MyArrayListV4() {
        elementData = new Object[DEFAULT_CAPACITY];
    }


    //사용자 지정시 사용자가 입력한 용량을 입력 받음
    public MyArrayListV4(int initialCapacity){
        elementData = new Object[initialCapacity];
    }


    //리스트의 크기 반환하기
    public int size(){
        return size;
    }


    //데이터 삽입 데이터 삽입시 리스트의 크기도 증가
    public void add(E e){
        if(size == elementData.length){
            grow();
        }
        elementData[size++] = e;
    }

    public void add(int index, E e){
        if(size == elementData.length){
            grow();
        }
        shiftRightFrom(index);
        elementData[index] = e;
        size++;

    }

    //코드 추가, 요소의 마지막 부터 index까지 오른쪽으로 밀기.
    private void shiftRightFrom(int index){
        for(int i = size-1; i >index; i--){
            elementData[i] = elementData[i-1];
        }
    }

    private void grow(){
        int oldCapacity = elementData.length;
        int newCapacity = oldCapacity*2;
        elementData = Arrays.copyOf(elementData, newCapacity);
    }

    public E remove(int index){
        E value = get(index);
        shiftLeftFrom(index);
        size--;
        elementData[size] = null;
        return value;
    }

    private void  shiftLeftFrom(int index){
        for(int i = index; i < size-1; i++){
            elementData[i] = elementData[i+1];
        }
    }


    //특정위치에 해당하는 인덱스 가져오기
    @SuppressWarnings("unchecked")
    public E get(int index){
        return (E) elementData[index];
    }

    //특정 위치의 데이터를 변경하기.
    public E set(int index, E e){
        E oldValue = get(index);
        elementData[index] = e;
        return oldValue;
    }

    public int indexOf(E o){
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
```
#### 배열을 직접 이용하지 않고 리스트라는 자료구조를 활용하게되어 배열을 보다 쉽게 이용할 수 있음.
#### 그러나 배열리스트의 단점은 배열의 특성 즉, 필요한 배열의 크기를 미리 확보해야만 함
#### 데이터가 얼마나 추가될지 예측할 수 없는 경우 나머지 공간은 사용되지 않고 낭비.
#### 추가적으로 배열의 특정 위치에 데이터 삽입시 기존 값들을 오른쪽 혹은 왼쪽으로 이동시켜야 하기 때문에 많은 데이터를 이동해야하는 경우에는 성능이 좋지 않음.
#### 낭비되는 메모리 없이 딱 필요한 만큼의 메모리를 확보해서 사용하고, 또 앞이나 중간에 데이터를 추가하거나 삭제할때 효율적인 자료구조?
#### 노드를 만들고 서로 노드를 연결하는 LinkedList 형식
