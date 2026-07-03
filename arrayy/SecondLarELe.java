package Arrayy;

public class SecondLarELe {
    public static void main(String[] args) {
        int[] arr = {2,5,6,72,3};
        int max = arr[0];
        int max1 =Integer.MIN_VALUE;
        int idx =0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max){
                idx=i;
                max = arr[i];
            }
        }
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>max1 && arr[i]<max){
                idx=i;
                max1 = arr[i];
            }
        }

        System.out.println(max1);
    }
}
