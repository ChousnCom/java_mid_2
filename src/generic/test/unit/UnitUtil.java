package generic.test.unit;


//두 유닛을 입력받아 체력이 높은 유닛을 반환 체력이 같을 경우 둘중 아무나 반환.
// 꼭 제네릭 메서드를 활용 할 것.
// 입력하는 유닛의 타입과 반환하는 타입의 유닛이 같아야만 함.
public class UnitUtil {
    public static <T extends BioUnit>  T maxHp(T origin, T target){
        return origin.getHp()>=target.getHp()? origin:target;
    }
}
