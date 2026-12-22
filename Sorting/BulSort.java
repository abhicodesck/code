public class BulSort {
    void Sort(int[] arr){
        for(int i =0; i<arr.length-1;i++){
            boolean isSorted = true;
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    isSorted = false;
                }
            }
            if(isSorted) break;
        }
        for(int x :arr){
            System.out.print(x+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {2,52,1,4,-1};
        new BulSort().Sort(arr);
    }
}
