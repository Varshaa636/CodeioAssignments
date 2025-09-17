package Week2;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int n=153;
        int original=n;
        int sum=0;
        while(n>0){
            int digit=n%10; //takes last digit
            sum+=digit*digit*digit; //cubeit and add
            n=n/10; //removes last digit
        }
        if(sum==original){
            System.out.println(original+" is an Armstrong number");
        }else{
            System.out.println(original+" is not an Armstrong number");
        }
    }
}
