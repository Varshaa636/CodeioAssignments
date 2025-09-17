package Week1;

public class MagicCalendar {
    public static void main(String[] args) {
        /*int year=2020; ->Leap Year
        int year=1900; ->Not a Leap Year */
        int year=2000;
        if((year%400==0)||(year%4)==0&&(year%100)!=0){
            System.out.println("Leap Year");
        }
        else{
            System.out.println("Not a Leap Year");
        }
    }
}
