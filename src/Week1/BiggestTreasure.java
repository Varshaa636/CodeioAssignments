package Week1;

public class BiggestTreasure {
    public static void main(String[] args) {
        //int a=10,b=25,c=7;
         //int a=5,b=5,c=9;
        int a=100,b=50,c=75;
        int largest;
        if(a>=b && a>=c){
           largest=a;
        }
        else if(b>=a && b>=c){
            largest=b;
        }else{
            largest=c;
        }
        System.out.println(largest);
    }
}
