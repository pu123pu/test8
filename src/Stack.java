import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Scanner;

public class Stack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String num = scanner.nextLine();
        char[] num1 = num.toCharArray();
        Deque<Character> deque = new ArrayDeque<>();
        for(int i=0;i<num1.length;i++){
            deque.push(num1[i]);
        }
        Iterator<Character> it = deque.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
     if (it.next().equals('{') &&it.next().equals('}')) {
        deque.pop();
        
     }
       }

    
    
    
    }
}
