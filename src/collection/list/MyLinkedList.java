package collection.list;

public class MyLinkedList<E> implements MyList<E> {
    private Node<E> first;
    private int size = 0;

    @Override
    public int size() {
        return size;
    }

    @Override
    public void add(E e) {
        Node<E> newNode = new Node<>(e);
        if(first == null){
            first = newNode;
        }else {
            Node<E> lastNode = getLastNode();
            lastNode.next = newNode;
        }
        size++;
    }

    @Override
    public void add(int index, E e) {
        Node<E> newNode = new Node<>(e);
        if(index==0) {
            newNode.next = first;
            first = newNode;
        }else{
            Node<E> prevNode = getNode(index-1);
            newNode.next = prevNode.next;
            prevNode.next = newNode;
        }
        size++;

    }

    @Override
    public E get(int index) {
        Node<E> node = getNode(index);
        return node.item;
    }

    @Override
    public E remove(int index) {
        Node<E> deleteNode = getNode(index);
        E oldvalue = deleteNode.item;
        if(index == 0){
            first = deleteNode.next;
        }else{
            Node<E> prevNode = getNode(index-1);
            prevNode.next = deleteNode.next;
        }
        deleteNode.item = null;
        deleteNode.next = null;
        size--;
        return oldvalue;
    }

    @Override
    public E set(int index, E element) {
        Node<E> setNode = getNode(index);
        E oldvalue = setNode.item;
        setNode.item = element;
        return oldvalue;
    }

    @Override
    public int indexOf(E o) {
        int index = 0;
        for(Node<E> x = first; x!=null; x = x.next){
            if(x.item.equals(o)){
                return index;
            }
        }
        return -1;
    }

    private Node<E> getLastNode(){
        Node<E> lastNode = first;
        while(lastNode.next!=null){
            lastNode = lastNode.next;
        }
        return lastNode;
    }

    private Node<E> getNode(int index){
        Node<E> node = first;
        for(int i=0;i<index;i++){
            node = node.next;
        }
        return node;
    }

    private static class Node<E>{
        E item;
        Node<E> next;

        public Node(E item){
            this.item = item;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Node<E> node = this;
            sb.append("[");
            while(node!=null){
                sb.append(node.item);
                if(node.next!=null){
                    sb.append(" -> ");
                }
                node = node.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
