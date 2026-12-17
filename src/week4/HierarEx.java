package week4;
class Mom{
    int height(){
        return 5;
    }
}
class sister extends Mom{
    int height2(){
        return 6;
    }
}
class Brother extends Mom{
    int height3(){
        return 7;
    }
}
public class HierarEx {
    public static void main(String[] args) {
        Brother obj=new Brother();
        System.out.println(obj.height3());
        System.out.println(obj.height());



    }
}
