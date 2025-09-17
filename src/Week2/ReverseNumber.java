package Week2;

public class ReverseNumber {
    public static void main(String[] args) {
        int n=12345; //original no
        int reversed=0; // store reversed no
        while(n!=0){
            int digit=n%10; //last digit
            reversed=reversed*10+digit; //add digit to reversed no
            n=n/10; //remove last digit
        }
        System.out.println("Reversed Number: "+reversed);
    }
}
