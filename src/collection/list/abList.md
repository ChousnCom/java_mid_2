# -리스트 추상화-

#### 기존에 직접 구현했던 리스트들의 공통 기능을 묵어 추상화를 시도.
```java
public interface MyList<E>{
    
    int size(); //리스트 크기
    void add(E e); //리스트 요소 추가
    void add(int index, E e); //특정 인덱스에 요소 추가
    E get(int index); // 요소값 가져오기
    E remove(int index);// 요소에서 값 제거
    E set(int index, E element); //특저 요소 값 수정
    int indexOf(E o);//해당하는 인덱스 반환
}
```

```java
public class BatchProgram {
    // private final MyArrayList<Integer> list = new MyArrayList<>();
    // -> 해당 클래스는 MyArrayList 나 MyLinkedList 즉 MyList의 구현체를 직접 생성해서 사용하고 있음
    // -> 이런 상황을 BatchProgram은 구체적인 클래스에 직접 의존한다 표현. -> 만약에 사용하는 리스트가 변경되야 하는 상황이라면,
    // 직접 코드도 수정해줘야 함.
    // -> 따라서 우리는 추상적인 MyList 인터페이스에 의존해서 사용할 거임
    // -> 이렇게 사용하게 되면 BatchProcessor를 생성하는 시점에 생성자를 통해 원하는 리스트 전략을 선택해서 전달하면 됨
    // ->

    private final MyList<Integer> list;

    public BatchProgram(MyList<Integer> list){
        this.list = list;
    }

    public void logic(int size){
        long startTime = System.currentTimeMillis();
        for(int i = 0; i<size; i++){
            list.add(0,i); //요소 앞에 추가
        }
        long endTime = System.currentTimeMillis();
        System.out.println("크기 : "  + size + " 계산 시간 :" + (endTime - startTime) + "ms");
    }
}
```
#### 기존에 구현했던 리스트를 활용하여 첫 요소에 작업을 추가하는 배치 프로그램 제작.
#### ->전 수업에서 언급했듯, 첫 번째 요소에 값을 계속 넣어야 하는 상황이 온다면 ArrayList 보다는 LinkedList가 더 효율적이라고 했음.

```java
 private final MyArrayList<Integer> list = new MyArrayList<>();
```
#### 그래서 해당하는 리스트를 선언을 시도하려 봤더니, 이렇게 되면 추후 다른 리스트를 써야하는 상황이 오면 직접 다른 리스트를 선언해야함

```java
//private final MyArrayList<Integer> list = new MyArrayList<>();
private final MyLinkedList<Integer> list = new MyLinkedList<>();
```
#### -> 이런식으로 배치 프로그램 안에서 수정이 일어나게 됨.
#### -> 즉, 인터페이스의 구현체인 구체적인 클래스에 배치 프로그램 클래스가 의존하게 되며 -> 이를 구체적인 클래스에 의존하게 된다 표현함.
#### 구체적인 클래스에 의존하게 되면 위에서 언급한바와 같이 코드 수정이 불가피 함.

#### 해결 방법은 해당 배치 프로그램을 생성하는 시점에서 리스트의 종류를 결정할 수 있다면>?
#### 즉, 추상적인 클래스에 의존화게 된다면 ==> 느슨한 결합을 유지하며, 확장에도 도움이 될것

```java
 private final MyList<Integer> list;

    public BatchProgram(MyList<Integer> list){
        this.list = list;
    }
 ```
#### -> 추상적인 클래스에 의존하게 만들어 생성자를 통해 외부에서 리스트의 종류를 받아오게 만들었다.
```java
public class BatchMain {
    public static void main(String[] args) {

        BatchProgram linkedBatch = new BatchProgram(new MyLinkedList<>());
        BatchProgram arrayBatch = new BatchProgram(new MyArrayList<>());
```
#### 해당 메인클래스를 보면 생성하는 시점에서 리스트의 종류를 넘겨줌
#### 이렇게 되면 배치프로그램의 코드는 전혀 변경하지 않고 원하는 리스트 종류를 런타임에 지정할 수 있게 되었다.
#### 생성자를 통해서 MyList의 구현체를 전달하고 있음.
#### 마치 의존관계과 외부에서 주입되는 것 같다고 해서 이것을 의존관계 주입이라고 지칭.
#### 생성자를 통해 의존관계를 주입 했기 때문에 생성자 의존관계 주입이라고 지칭.

# -컴파일 타임, 런타 의존관계-

### 컴파일 타임 의존관계 :
#### 자바가 컴파일 시점에서 보는 의존 관계임. 클래스에서 바로 보이는 의존관계라고 할 수 있음. 
#### 실행을 하지 않아도 소스 코드에 정적으로 나타나는 의존 관계.
```java
 private final MyList<Integer> list;

    public BatchProgram(MyList<Integer> list){
        this.list = list;
    }
```
#### ex. 해당 클래스를 보면 MyList 라는 클래스에 의존하고 있음. 

```java
public class MyArrayList<E> implements MyList<E>{
```
#### 해당 구현체 또한 MyList 라는 추상적인 클래스에 의존하고 있다고 봄.
#### 위 2개의 예시와 같이 컴파일 시점에서 코드에서 보이는 직관적인 의존관계를 컴파일 시점 의존관계라 봄.


### 런타임 의존관계:
#### 런타임 의존관계는 실제 프로그램이 작동할때 보이는 의존관계. 주로 생성된 인스턴스와 그것을 참조하는 의존관계
#### 프로그램이 실행될때, 인스턴스간의 의존관계라고 볼 수 있음. 런타임 의존관계는 프로그램 실행 중에 계속 변할 수 있음.

```java
 private final MyList<Integer> list;

    public BatchProgram(MyList<Integer> list){
        this.list = list;
    }

public class BatchMain {
    public static void main(String[] args) {

        BatchProgram linkedBatch = new BatchProgram(new MyLinkedList<>());
        BatchProgram arrayBatch = new BatchProgram(new MyArrayList<>());
 ```
#### 다음 코드를 보자 기본적으로 BatchProgram은 지금 추상적인 것에 의존 중이다.
#### 그리고 해당 배치프로그램을 사용하는 메인에서는 서로다른 리스트를 생성하여 생성하는 시점에서 원하는 형태의 리스트를 골라 생성할 수 있음.

#### 이런식으로 런타임 시점에서 의존관계를 결정하였기 때문에 BatchProgram의 코드의 변경 없이 유연하게 확장이 가능해짐

```java
private final MyLinkedList<Integer> list = new MyLinkedList<>();
```
#### 만약 BatchProgram 에서 컴파일 타임 의존관계를 정의했다면? -> 다른 리스트를 사용하고자 할때 코드 수정이 불가피 하다
#### 이는 서로 의존하고 있는 관계의 결합도가 매우 높다고 할 수 있음.

#### 느슨한 결합을 위해선는?
#### 클라이언트 클래스(BathProgram) 는 컴파일 타임에 추상적인 것에 의존하고 런타임에 의존관계 주입 (여기서는 생성자 주입) 을 통해 구현체를 주입받는다면 
#### 우리가 설계했던 인터페이스의 구현을 좀더 자유롭게 확장가능함.

### 이런한 패턴을 전락 패턴(Strategy Pattern)
#### MyList가 전략을 정의하는 인터페이스가 되고, 각 구현체들이 구체적인 전략이 됨.
#### 그리고 클라이언트 클래스가 추상적인 것에 의존하므로써, 해당 클래스의 코드 변경 없이 손쉽게 교체 가능함.

# -직접 구현한 리스트의 성능차이-
### 1. 요소 추가.
#### -ArrayList-
```java
====MyArrayList 결과===
요소 맨앞에 추가 결과 -> size : 50000 수행 시간 : 1476ms
중간 추가 결과 -> size : 50000 수행 시간 : 659ms
요소 맨뒤에 추가 결과 -> size : 50000 수행 시간 : 1ms
```
#### 앞에 추가(삭제) O(n)
#### 평균 추가 (삭제) O(n)
#### 뒤에 추가(삭제) O(1)
#### 인덱스 조회 O(1)
#### 검색 O(n)

#### -LinkedList-
```java
요소 맨앞에 추가 결과 -> size : 50000 수행 시간 : 2ms
중간 추가 결과 -> size : 50000 수행 시간 : 1148ms
요소 맨뒤에 추가 결과 -> size : 50000 수행 시간 : 2194ms
```
#### 앞에 추가(삭제) O(1)
#### 평균 추가 (삭제) O(n)
#### 뒤에 추가(삭제) O(n)
#### 인덱스 조회 O(n)
#### 검색 O(n)

#### 대부분의 경우 배열리스트가 연결리스트보다 성능이 더 좋음, 같은 시간 복잡도라도 CPU 캐시 최적화 및 메모리 접근 패턴때문에 배열 리스트가 더 나은 성능을 보여주는 경우가 더 많음

#### 데이터를 앞쪽에서 자주 추가하거나 삭제할 일이 있다면 연결리스트를 고려하되, 전반적으로는 배열리스트가 더 효율이 좋게 나옴.


