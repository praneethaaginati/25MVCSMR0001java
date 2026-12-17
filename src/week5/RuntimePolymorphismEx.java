package week5;

class PraneethaDad{
    void laddu(){
        System.out.println("PraneethaDad won");
    }
}
class Praneetha extends PraneethaDad{
    void laddu(){
        System.out.println("Praneetha won");
    }
    void jumka(){
        System.out.println("lackme jumka");
    }
}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        PraneethaDad obj = new PraneethaDad();
         Praneetha obj1= new Praneetha();
        PraneethaDad obj = new Praneetha();
         obj.laddu();
         obj1.jumka();
    }
}
/*PraneethaDad obj = new Praneetha();
   reference           actual object
 */