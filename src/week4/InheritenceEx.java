package week4;
class PraneethaDad{
    int height(){
        return 6;
    }
}
class Praneetha extends PraneethaDad{
    int height(){
        return 7;
    }

}

public class InheritenceEx {
    public static void main(String[] args) {
        Praneetha obj = new Praneetha();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5
single
multilevel
hierarchial
java doesn't support multiple and hybrid
 */