package collection.list;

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
