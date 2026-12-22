package Stackk;

import Queuue.Q;

public class Stackimp {
    public static void main(String[] args) {
        Q obj = new Q(5);
        obj.enqueue(7);
        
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
