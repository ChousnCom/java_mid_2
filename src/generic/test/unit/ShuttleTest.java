package generic.test.unit;

public class ShuttleTest {
    public static void main(String[] args) {
        Shuttle<Marine> marineShuttle = new Shuttle<>();

        marineShuttle.in(new Marine("해군1", 120));
        marineShuttle.showInfo();

        Shuttle<Zergling> zergShuttle = new Shuttle<>();
        zergShuttle.in(new Zergling("저글링1",300));
        zergShuttle.showInfo();

        Shuttle<Zealot> zealotShuttle = new Shuttle<>();
        zealotShuttle.in(new Zealot("질럿1", 30));
        zealotShuttle.showInfo();

    }
}
