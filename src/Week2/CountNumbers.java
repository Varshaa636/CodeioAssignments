package Week2;

public class CountNumbers {
    public static void main(String[] args) {
        int arr[]={5,-3,0,12,-9,0,7};
        int pos=0,neg=0,zero=0;
        for(int i=0;i<arr.length;i++) { //arr.length-> 7
            if (arr[i] > 0) {
                pos++;
            } else if (arr[i] < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        System.out.println("Positive Count: "+pos);
        System.out.println("Negative Count: "+neg);
        System.out.println("Zero Count: "+zero);
    }
    }

