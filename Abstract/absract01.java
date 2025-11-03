package Abstract;
abstract class GameCharacter {
    abstract void attack();
}

class Warrior extends GameCharacter {
    void attack() {
        System.out.println("Sword Attack!");
    }
}

class Archer extends GameCharacter {
    void attack() {
        System.out.println("Arrow Shot!");
    }
}
public class absract01 {

    public static void main(String[] args){
        GameCharacter obj;
        obj = new Warrior();
        obj.attack();
        obj = new Archer();
        obj.attack();
    }
}