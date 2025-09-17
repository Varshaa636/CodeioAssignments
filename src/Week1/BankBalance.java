package Week1;

public class BankBalance {
    public static void main(String[] args) {
        //int balance=250;
        //int balance=0;
        int balance=-120;
        if(balance>0){
            System.out.println("Positive Balance");
        }
        else if(balance<0){
            System.out.println("Overdraft");
        }
        else{
            System.out.println("Zero Balance");
        }
    }
}
