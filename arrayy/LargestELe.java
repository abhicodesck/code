package Arrayy;
public class LargestELe {
    public static void main(String[] args) {
        int[] arr = {2,5,7,4,2};
        int max = 0;
        int idx =0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max){
                idx=i;
                max = arr[i];
            }
        }
        System.out.println(arr[idx]);
    }
}
