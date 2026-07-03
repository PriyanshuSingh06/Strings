
package Stack;

import java.util.*;
class StackExample{
    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);

        
        System.out.println(stack);
        System.out.println("Top element: " + stack.peek());
        System.out.println("Stack size: " + stack.size()); 
        
        System.out.println("Popped element: " + stack.pop()); 
        System.out.println("Top element after pop: " + stack.peek()); 
    }
}