package Week2;

public class SquareNumbers {
    public static void main(String[] args) {
        int n=15;
        System.out.println("Squares of number from 1 to "+n+":");
        for(int i=1;i<=n;i++){
            int squares=i*i;
            System.out.println(i+ "^2="+squares);
        }
    }
}
