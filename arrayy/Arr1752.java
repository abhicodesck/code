package Arrayy;

public class Arr1752 {
    boolean CheckRs(int[] arr){
        for(int r=0; r<arr.length;r++){
            boolean sorted = true;
            for(int i = 0;i<arr.length-1;i++){
                if(arr[i]>arr[i+1]){
                    sorted = false;
                    break; 
                }
                if(sorted) return true;
            }
            for(int j=0; j<arr.length-1;j++){
                arr[j]=arr[j+1];
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        new Arr1752().CheckRs(arr);
        System.out.println(new Arr1752().CheckRs(arr));
    }
}
