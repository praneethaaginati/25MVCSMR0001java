package week2;
class Bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(){
        System.out.println(amount-500);
    }
}
public class Bank_example {
    public static void main(String[] args){
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.withdraw();
        obj.checkbalance();
    }
}
