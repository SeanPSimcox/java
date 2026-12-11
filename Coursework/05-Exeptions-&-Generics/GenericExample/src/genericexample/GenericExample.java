package genericexample;

import java.util.Stack;
import mycollections.Box;

/**
 *
 * @author speciosr
 */
public class GenericExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        Box<String> myNames = new Box("Rich", 34);
        Box<Integer> myValues = new Box(234, 453);
        
        System.out.println(myNames);
        System.out.println(myValues);
        
        Stack<Integer> stackNum = new Stack();
        
        stackNum.push(65);
        stackNum.push(34);
        stackNum.push(4382384);
        
        System.out.println(stackNum);
        Integer temp = stackNum.pop();
        System.out.println(temp);
        System.out.println(stackNum);
        System.out.println(stackNum.peek());
        stackNum.add(0, 7654744);
        System.out.println(stackNum);
        temp = stackNum.pop();
        temp = stackNum.pop();
        temp = stackNum.pop();
        
        
        
        
    }
    
}