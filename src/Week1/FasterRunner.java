package Week1;

public class FasterRunner {
    public static void main(String[] args) {
        /*int time1=12;
        int time2=10; ->Varun
        int time1=15;
        int time2=20; ->Arjun */
        int time1=18;
        int time2=18;
        if(time1<time2){ //12<10->F
            System.out.println("Arjun");
        }
        else if(time2<time1){ //10<12->T
            System.out.println("Varun");
        }
        else{
            System.out.println("Tie");
        }
    }
}
