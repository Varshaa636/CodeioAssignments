package Week2;

import java.util.Arrays;
public class SecondLargest {
    public static void main(String[] args) {
        int arr[]= {14, 28, 19, 33, 45, 12};
        //sort the array
        Arrays.sort(arr); // {12,14,19,28,33,45}
        //2nd largest is at index-2
        int secondLargest=arr[arr.length-2];
        System.out.println("The Second Largest Element: "+secondLargest);

    }
}
