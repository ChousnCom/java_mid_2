package generic.ex4;

//# 제네릭 메서드

public class GenericMethod {

    //1.Object 타입의 오브젝트 정보를 반환하는 메서드
    public static Object objectMethod(Object obj){
        System.out.println("obj = " + obj);
        return obj;
    }


    //해당 메서드에서만 한정적으로 제네릭을 사용하는 제네릭 메서드
    public static <T> T genericMethod(T t){
        System.out.println("genericPrint = " + t);
        return t;
    }

    public static <T extends Number> T numberMethod(T t){
        System.out.println("bound Print = " + t);
        return t;
    }
}
