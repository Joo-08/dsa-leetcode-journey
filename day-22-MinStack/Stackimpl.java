/* Satck : 1
Question :  Stack Implementation
Difficulty : Easy
Solution :
*/
public class Stackimpl {

    static class ArrayStack {
        private  int data[] ;
        private int top = -1;
        ArrayStack(){
            data = new int[2];
        }
        int size() {
            return top+1;
        }
        boolean isEmpty(){
            return top==-1;
        }
        private void grow(){
            int bigger[] = new int[2*data.length];
            for (int i=0;i<data.length;i++) {
                bigger[i]=data[i];
            }
            data=bigger;
        }
        void push(int value){
            if (top==data.length-1) {
                grow();
            }
            data[++top]=value;
        }
        int pop(){
            if (isEmpty()) {
                throw new RuntimeException("Stack is Empty");
            }
            int value = peek();
            top--;
            return value;   
        }
        int peek(){
            if (isEmpty()) {
                throw new RuntimeException("Stack is Empty");
            }
            return data[top];
        }
    }
    public static void main(String[] args) {
        ArrayStack stack = new ArrayStack(); // no capacity needed
        stack.push(10);
        stack.push(20);
        stack.push(30); // the array grows from 2 to 4 here
        System.out.println("Pop: " + stack.pop());   // 30
        System.out.println("Peek: " + stack.peek()); // 20
        System.out.println("Size: " + stack.size()); // 2
    }
}
