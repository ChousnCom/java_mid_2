package collection.link;

public class Node {
    Object item;
    Node next;

    public Node(Object item) {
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
        Node node = this; //자기 자신부터 순회하면서 출력하게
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
