package Arrayy;

import java.util.ArrayList;

public class UniontwoArr {
    public static ArrayList<Integer> unionn(int[] arr1, int[] arr2){
        ArrayList<Integer> arr = new ArrayList<>();
        int i=0,j=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                if(arr.isEmpty() || arr.get(arr.size()-1)!= arr1[i])
                arr.add(arr1[i]);
            i++;
        
        }
            else if(arr1[i]>arr2[j]){
                if(arr.isEmpty() || arr.get(arr.size()-1)!= arr2[j])
                arr.add(arr2[j]);
            j++;
            }
            else{
                if(arr.isEmpty() || arr.get(arr.size()-1)!= arr1[i])
                arr.add(arr1[i]);
            i++;
            j++;
            }
        }
         while (i < arr1.length) {
            if (arr.isEmpty() || arr.get(arr.size() - 1) != arr1[i])
                arr.add(arr1[i]);
            i++;
        }

        while (j < arr2.length) {
            if (arr.isEmpty() || arr.get(arr.size() - 1) != arr2[j])
                arr.add(arr2[j]);
            j++;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr1 = {1,2,4,5};
        int[] arr2 ={2,2,6};
        System.out.println(new UniontwoArr().unionn(arr1, arr2));
    }
}









