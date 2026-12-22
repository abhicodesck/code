package Queuue;
public class Q {
    int size=5;
    int[] arr = new int[size];
    int start = -1;
    int end=-1;
    int currSize = 0;
    public Q (int size) {
        this.size = size;
        arr = new int[size];
    }
     void enqueue(int n){
        if(currSize==size){
            System.out.println("Queue is full");
            return;
        }
        if(currSize==0){
            start = 0;
            end = 0;
        }
        else{
            end = (end+1) % size;
        }
        arr[end] = n;
        currSize++;
    }
    int peek(){
        if(start==-1){
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[start];
    }
    int deenqueue(){
        if(currSize==0){
            System.out.println("Queue is Empty");
            return -1;
        }
        int value = arr[start];

        start = (start+1) %1;

        currSize--;
        return value;
    }
    void display(){
        if(currSize==0){
            System.out.println("Queue is Empty");
            return;
        }
        System.out.print("Queue :");
        System.out.println();
        int index = start;

        for(int i=0;i<currSize;i++){
            System.out.print(arr[index]+" ");
            index = (index+1)%size;
        }
        
    }
}
