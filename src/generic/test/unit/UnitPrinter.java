package generic.test.unit;


//UnitPrinter.printV1 ==> 제네릭 메서드로 구현 해야함.
//UnitPrinter.printv2 ==> 와일드 카드로 구현해보자.
public class UnitPrinter {

    public static<T extends BioUnit> void printV1(Shuttle<T> shuttle){
        T t = shuttle.out();
        System.out.println(t);
    }

    public static void printV2(Shuttle<? extends BioUnit> shuttle){
        BioUnit unit = shuttle.out();
        System.out.println(unit);
    }
}
