/* Satck : 2
Question :  Min Stack(155)
Description : 
Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
Implement the MinStack class:
MinStack() initializes the stack object.
void push(int value) pushes the element value onto the stack.
void pop() removes the element on the top of the stack.
int top() gets the top element of the stack.
int getMin() retrieves the minimum element in the stack.
You must implement a solution with O(1) time complexity for each function.
Example 1:
Input
["MinStack","push","push","push","getMin","pop","top","getMin"]
[[],[-2],[0],[-3],[],[],[],[]]
Output
[null,null,null,null,-3,null,0,-2]
Explanation
MinStack minStack = new MinStack();
minStack.push(-2);
minStack.push(0);
minStack.push(-3);
minStack.getMin(); // return -3
minStack.pop();
minStack.top();    // return 0
minStack.getMin(); // return -2
Constraints:
-231 <= val <= 231 - 1
Methods pop, top and getMin operations will always be called on non-empty stacks.
At most 3 * 104 calls will be made to push, pop, top, and getMin.
Difficulty : Medium
Solution :
*/
class MinStack1 {
    private static class Node{
        final int value;
        final int min;
        final Node next;

         Node(int value, int min, Node next) {
            this.value = value;
            this.min = min;
            this.next = next;
        }
    }
    private Node head;

    public MinStack1() {

    }
    
    public void push(int value) {
        int min;
        if(head == null){
            min = value;
        }
        else if(value < head.min){
            min = value;
        }
        else{
            min = head.min;
        }
        head = new Node(value,min,head);
    }
    
    public void pop() {
        head = head.next;
    }
    
    public int top() {
        return head.value;
    }
    
    public int getMin() {
        return head.min;
    }
}

public class MinStack {
    public static void main(String[] args) {
        MinStack1 s = new MinStack1();

        s.push(5);
        s.push(3);
        s.push(7);
        System.out.println(s.getMin());  // 3
        s.push(2);
        System.out.println(s.getMin());  // 2
        s.pop();
        System.out.println(s.top());     // 7
        s.pop();
        System.out.println(s.getMin());  // 3
    }
}