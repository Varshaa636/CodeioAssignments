package Week1;

public class RobotAssistant {
    public static void main(String[] args) {
       /*int a=10;
       int b=5;
       int op=1; ->15 */
        /*int a=20;
        int b=4;
        int op=4; ->5 */
        int a=6;
        int b=7;
        int op=3;
        int result=0;
        if(op==1){
            result=a+b;
        }else if(op==2){
            result=a-b;
        }else if(op==3){
            result=a*b;
        }else if(op==4){
            result=a/b;
        }
        System.out.println(result);
    }
}
