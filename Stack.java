package task1;

public class Stack {
    private int size;
    private int[] stackarry;
    private int top;

    public Stack(int s) {
        size = s;
        stackarry = new int[size];
        top = -1;
    }

    public void push(int val) {
        if (top == size - 1) {
            System.out.println("the Stack is full cant be push");
        } else {
            stackarry[++top] = val;
            System.out.println(+val + " is added in stack");
        }
    }

    public int pop() {
        if (top == -1){
            System.out.println("the Stack is empty cant be pop");
            return 0;
        }
        else {
            return stackarry[top--];
        }
    }

    public int peek() {
        if (top == -1){
            System.out.println("the stack is empty cant be peek");
            return 0;
        }
        else {
            return stackarry[top];
        }
    }

    public boolean IsEmpty(){
        if(top == -1)
            return true;
        else
            return false;
    }

    public void display(){
        if(top == -1)
            System.out.println("the Stack is empty");
        else {
            for(int x = 0 ; x <= top ; x++){
                System.out.print(stackarry[x]+"\t");
            }
        }
    }

}
