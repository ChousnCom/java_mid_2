# -LinkedList-
#### -> 기존 배열 리스트의 한계==필요한 배열의 크기를 미리 확보해야 함.
#### 데이터가 얼마나 추가될지 예측할 수 없는 경우 남은 공간은 사용되지 않고 낭비됨.

#### 배열의 앞이나 중간에 데이털르 추가하면 추가할 데이터의 공간을 확보하기 위해 기존 데이터들을 오른쪽으로 이동하거나 왼쪽으로 이동해야 함.
#### 데이터 양이 많다면 수많은 데이터의 이동이 필요해질 수 도 잇으므로 성능이 좋지 않음.

### -노드와 연결-
#### 낭비되는 메모리 없이 딱 필요한 만큼만 메모리를 확보해서 사용하고, 또 앞이나 중간에 데이터를 추가 및 삭제시 효율적인 자료구조가 존재
#### 노드를 만들고 각 노드를 서로 연결하는 방식
```java
public class Node {
    Object item;
    Node next;
```
#### -> 내부에 저장할 데이터인 item, 다음으로 연결할 노드의 참조인 next로 구성

```java
    public Node(Object item) {
        this.item = item;
    }
 ```

### -노드 활용-
```java
public class NodeMain1 {
    public static void main(String[] args) {
        Node first = new Node("A");
        first.next = new Node("B");
        first.next.next = new Node("C");

        System.out.println("모든 노드 탐색하기");
        Node x = first;
        while(x!=null){
            System.out.println(x.item);
            x = x.next;
        }
    }
}
```
### -노드의 생성 및 연결과정-
```java
Node first = new Node("A");
```
#### first => 첫 노드 생성시 x001(임의 참조값)메모리 공간과 함께 A가 담겨 있는 모습
#### first 변수에 생성된 노드의 참조값을 보관.
#### (A | null){x001} => 이런 모습.

```java
first.next = new Node("B");
```
#### Node 인스턴스를 생성하고 item B를 넣어줌.
#### first.next = x002; 처음 만든 노드의 next필드에 새로 만든 노드의 참조값을 넣어줌.
#### -> 이렇게 되면 첫 노드와 두 번째 노드가 연결
#### (A | x002){x001} --> (B | null{x002}

```java
  first.next.next = new Node("C");
 ```
#### 다시 노드 인스턴스를 생성하고 item에 C를 넣어줌
#### first.next.next -> 두 번째 만든 노드의 next필드에 새로 만든 인스턴스의 참조값을 넣어줌
#### 이 과정에서 두 번째 노드와 새 번째 노드가 연결.
#### (A | x002) -> (B | x003) -> (C | null){x003}

#### 연결 노드를 찾을 때
```java
Node x = first;
        while(x!=null){
            System.out.println(x.item);
            x = x.next;
        }
```
#### 각 노드의 next필드를 호출 시 찾을 수 있음.
#### 연결의 끝은 next필드의 참조가 null이므로 자동으로 탐색 중단하고 반복 탈출

#### 즉 노드의 구성은 item과 연결할 참조값이 들어있는 next로 구성. ==> 내부에 데이터와 다음 노드에 대한 참조를 가지고 있음.
#### 각 노드를 연결해서 사용하는 자료 구조로 리스트를 만들 수 있는데, 이것을 연결 리스트라고 지칭.

#### 연결 리스트는 배열의 리스트 단점인, 메모리 낭비, 중간 위치의 데이터 추가에 대한 성능 문제를 어느정도 극복 가능
#### 리스트? ==> 순서가 있고, 중복을 허용하는 자료구조

### -구현-
```java
private Node first; //첫 노드의 위치
private int size = 0; // 자료구조의 크기
```

```java
    //O(n)
public void add(Object o){
    Node node = new Node(o);
    if(first == null){ //처음 요소에 삽입시 -> 아무것도 없을 경우 first = 새로운 노드를 생성
        first = node;
    }else{ // 첫 노드가 아닐 경우에는 마지막 요소뒤에 삽입 -> 마지막 요소를 가져와 그 마지막 요소 뒤에 삽입.ㄴ
        Node lastNode = getLastNode();
        lastNode.next = node;
    }
    size++; // 요소가 삽입 될때마다 linkedList의 크기 증가
    }
 ```
#### 마지막에 데이틀 추가 O(n)
#### -> 마지막 노드를 찾는데 있어 결국 반복으로 다음 노드의 참조가 null일때 까지 순회 하기때문에.

```java
//O(n)
    public Object set(int index, Object o){
        Node x = getNode(index); //특정 인덱스의 노드를 찾아옴
        Object oldValue = x.item; //그 인덱스에 해당하는 노드의 값을 가져옴
        x.item = o; //기존에 있던 값을 새로운 요소로 갱신
        return oldValue; //기존 값 반환
    }
```
#### 특정 인덱스에 해당하는 값을 수정 O(n);
#### 마찬가지 -> 수정하고자 하는 노드를 찾는데 순회할 것이기 때문

```java
 public int indexOf(Object o){
        int index = 0;
        for(Node x = first; x!=null; x = x.next){
            if(o.equals(x.item)){
                return index;
            }
            index++;
        }
        return -1;
    }
 ```
#### 인덱스와 해당 하는 아이템이 있다면 인덱스 반환. O(n)

#### -> 연결 리스트를 통해 데이터를 추가하는 방식은 꼭 필요한 메모리만 사용.
#### -> 따라서 배열 리시트의 단점인 메모리 낭비를 해결 가능.

### -추가 구현-

```java
  public void add(int index, Object e){
        Node newNode = new Node(e);
        if(index == 0 ){
            newNode.next = first; //새로운 노드의 참조는 기존 첫 노드로 참조를 하게 됨
            first = newNode; //그 후, 첫 노드가 다시 새로운 노드를 참조하도록
        }else{
            Node prevNode = getNode(index-1); // 이전 노드의 참조를 구해옴.
            newNode.next = prevNode.next; //새로운 노드의 참조가 이전 노드가 참조하고 있는 위치로 참조. 
            prevNode.next = newNode; //이전 노드는 다시 새로운 노드를 참조하도록 갱신.
        }
        size++; //노드가 추가되었으므로 리스트의 크기 증가.
    }
```
#### 기존의 add메서드는 마지막요소에만 값을 추가 할 수 있었음.
#### 데이터의 추가 위치에 따라 노드간 참조가 달라짐


```java
 public Object remove(int index){
        Node deleteNode = getNode(index); //현재 삭제하고자하는 노드의 위치를 받아옴
        Object removedItem = deleteNode.item; // 삭제하고자 하는 노드의 value.
        if(index==0){ //첫 요소에 대해 삭제시
            first = deleteNode.next; //첫 요소는 기존 삭제하고하는 노드가 참조하고있는 노드의 참조로 갱신
        }else{
            Node prev = getNode(index-1); //첫 요소가 아닐시 이전 노드를 가져옴
            prev.next = deleteNode.next; //이전 노드의 참조는 ==> 삭제하고자하는 노드의 참조로 다시 갱신
        }
        deleteNode.item = null; //삭제하고자 하는 노드의 값을 비움
        deleteNode.next = null; //삭제하고자 하는 노드의 참조를 비움 -> 연결을 끊기
        size--; // 삭제시 리스트 크기 감소
        return removedItem; //삭제된 요소 반환.
    }
```

### -제네릭을 적용한 연결리스트-
```java

public class MyLinkedListV3<E> {
    private Node<E> first; //첫 노드의 위치
    private int size = 0; // 자료구조의 크기

    //O(n)
    public void add(E o){
        Node<E> node = new Node<>(o);
        if(first == null){ //처음 요소에 삽입시 -> 아무것도 없을 경우 first = 새로운 노드를 생성
            first = node;
        }else{ // 첫 노드가 아닐 경우에는 마지막 요소뒤에 삽입 -> 마지막 요소를 가져와 그 마지막 요소 뒤에 삽입.ㄴ
            Node<E> lastNode = getLastNode();
            lastNode.next = node;
        }
        size++; // 요소가 삽입 될때마다 linkedList의 크기 증가
    }

    //추가 코드 -> 마지막 요소가 아닌 중간위치에 데이터 삽입
    public void add(int index, E e){
        Node<E> newNode = new Node<>(e);
        if(index == 0 ){
            newNode.next = first;
            first = newNode;
        }else{
            Node<E> prevNode = getNode(index-1);
            newNode.next = prevNode.next;
            prevNode.next = newNode;
        }
        size++;
    }

    //추가 코드 - > 요소 삭제하기
    public E remove(int index){
        Node<E> deleteNode = getNode(index);
        E removedItem = deleteNode.item;
        if(index==0){
            first = deleteNode.next;
        }else{
            Node<E> prev = getNode(index-1);
            prev.next = deleteNode.next;
        }
        deleteNode.item = null;
        deleteNode.next = null;
        size--;
        return removedItem;
    }

    private Node<E> getLastNode(){
        Node<E> x = first;
        while(x.next != null){ //마지막 요소의 next는 null이므로.
            x = x.next;
        }
        return x; // - >마지막 요소 반환
    }

    //O(n)
    public E set(int index, E o){
        Node<E> x = getNode(index); //특정 인덱스의 노드를 찾아옴
        E oldValue = x.item; //그 인덱스에 해당하는 노드의 값을 가져옴
        x.item = o; //기존에 있던 값을 새로운 요소로 갱신
        return oldValue; //기존 값 반환
    }

    private Node<E> getNode(int index){
        Node<E> x = first;
        for(int i = 0; i<index; i++){
            x = x.next;
        }
        return x;
    }

    //O(n)
    public E get(int index){
        Node<E> x = getNode(index);
        return x.item;
    }

    //O(n)
    public int indexOf(E o){
        int index = 0;
        for(Node<E> x = first; x!=null; x = x.next){
            if(o.equals(x.item)){
                return index;
            }
            index++;
        }
        return -1;
    }

    public int size(){
        return size;
    }

    @Override
    public String toString() {
        return "MyLinkedListV1{" +
                "first=" + first +
                ", size=" + size +
                '}';
    }

    private static class Node<E>{
        E item;
        Node<E> next;

        public Node(E item) {
            this.item = item;
        }

//    @Override
//    public String toString() {
//        return "Node{" +
//                "item=" + item +
//                ", next=" + next +
//                '}';
//    }

        //[A -> B -> C] 향태로 출력하고자 함
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Node<E> node = this; //자기 자신부터 순회하면서 출력하게
            sb.append("[");
            while(node != null){
                sb.append(node.item); //노드의 각 요소를 출력
                if(node.next != null){
                    sb.append(" -> "); //노드의 next가 참조하는 값이 존재한다면
                }
                node = node.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
```

### 참고 : Node 클래스는 외부에서는 사용하지 않으므로 중첩 클래스로 설계.
