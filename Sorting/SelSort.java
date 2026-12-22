public class SelSort {
    void Sortt(int arr[]){
        int n = arr.length-1;
        for(int i= 0; i<n;i++){
            int mid = i;
            for(int j=i+1;j<n;j++){
                if(arr[mid]>arr[j]){
                    mid = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[mid];
            arr[mid] = temp;
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,4,5,3,-1,4};
        new SelSort().Sortt(arr);
    }
}
