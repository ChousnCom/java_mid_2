package collection.list;


//첫 요소에만 데이터를 계속 추가해야 하는 배치 프로그램인 상황
//이 경우에는 링크드 리스트가 훨씬 더 효율이 좋음.
public class BatchMain {
    public static void main(String[] args) {

        BatchProgram linkedBatch = new BatchProgram(new MyLinkedList<>());
        BatchProgram arrayBatch = new BatchProgram(new MyArrayList<>());
        //-> 참고로 생성시점에 원하는 리스트로 생성해줌 - > 의존관계 주입(생성자를 통해서 의존관계를 주입했기 때문에 생성자 의존관계 주입)


        linkedBatch.logic(50_000);
        arrayBatch.logic(50_000);
    }
}
