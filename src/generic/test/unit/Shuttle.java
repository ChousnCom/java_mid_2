package generic.test.unit;

public class Shuttle <T extends BioUnit>{
    private T army;

    public void in (T army){
        this.army = army;
    }

    public T out(){
        return army;
    }

    public void showInfo(){
        System.out.println("이름 : " + army.getName() + " HP : " +army.getHp());
    }
}
