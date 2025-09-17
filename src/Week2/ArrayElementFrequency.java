package Week2;

public class ArrayElementFrequency {
    public static void main(String[] args) {
        int arr[]={2,4,2,6,2,9,6};
        boolean visited[]=new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]) //already checked
                continue;  //skipped
            int freq=1;     //start frequency at 1 for element i
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    freq++; //increase frequency
                    visited[j]=true; //mark
                }
            }
            System.out.println(arr[i] + " appears " + freq+ " times ");
        }
    }
}
