package collection.link;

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
