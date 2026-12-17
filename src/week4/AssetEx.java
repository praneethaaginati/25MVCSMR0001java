package week4;
class suresh {
    int asset() {
        return 10000;
    }

}

class praneetha extends suresh {
    int asset() {
        return 20000;
    }


}
public class AssetEx {
    public static void main(String[] args) {
        suresh obj = new suresh();
        System.out.println(obj.asset());
        praneetha obj1 = new praneetha();
        System.out.println(obj1.asset());


    }
}
