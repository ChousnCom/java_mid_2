package generic.test.unit;

public class UnitUtilTest {
    public static void main(String[] args) {
        Marine m1 = new Marine("Marine1", 40);
        Marine m2 = new Marine("Marine2", 50);

        Zealot z1 = new Zealot("Zealot1", 40);
        Zealot z2 = new Zealot("Zealot2", 60);

        Marine biggerHpMarine = UnitUtil.maxHp(m1, m2);
        System.out.println("biggerHpMarine = " + biggerHpMarine);

        Zealot higherZealot = UnitUtil.maxHp(z1, z2);
        System.out.println("higherZealot = " + higherZealot);

    }
}
