package Week2;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n=1221;
        int original=n;
        int reversed=0;
        while(n>0){
            int digit=n%10; //get last digit
            reversed=reversed*10+digit;
            n=n/10; //remove last digit
        }
        if (original == reversed) {
            System.out.println(original + " is a Palindrome.");
        } else {
            System.out.println(original + " is not a Palindrome.");
        }
    }
}
