package Stackk;

public class Stackimp {
    public static void main(String[] args) {
        stimp obj = new stimp(5);
        obj.push(7);
        System.out.println(obj.size());
    }

}
    class stimp{
        int size;
        int[] arr;
        int top =-1;
        stimp(int size){
            this.size = size;
            arr = new int[size];
        }
        void pop(){
            if(top==-1){
                System.out.println("stack is empty");
                return;
            }
            top = top-1;
        }
        void push(int s){
            if (top == size - 1) {
                System.out.println("Stack is full");
                return;
            }
            top = top+1;
            arr[top]= s;
        }
        int peek(){
            if(top==-1){ 
                System.out.println("stack is empty!");
                return -1;
            }
            return arr[top];
        }
        int size(){
            if(top<0){
                System.out.println("stack is empty");
                return -1;
            }
            return top+1;
        }
    }
