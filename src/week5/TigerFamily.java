package week5;
class sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }
}
class puliBidda extends sherni{
    void eatingGame(){
        System.out.println("puliBidda won");
    }
}
class pulichinnaBidda extends puliBidda {
    void eatingGame() {
        System.out.println("pulichinnaBidda won");
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        sherni obj = new pulichinnaBidda();
        obj.eatingGame();

    }
}