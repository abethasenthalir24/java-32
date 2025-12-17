import java.util.*;

public class QueuePalindrome {
    public static boolean isPalindrome(Queue<Integer> queue) {
        if (queue.isEmpty()) return true;

        Stack<Integer> stack = new Stack<>();
        int size = queue.size();

        for (Integer num : queue) {
            stack.push(num);
        }

        
        for (Integer num : queue) {
            if (!num.equals(stack.pop())) {
                return false; 
            }
        }

        return true; 
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(2);
        queue.add(1);

        if (isPalindrome(queue)) {
            System.out.println("The queue is a palindrome.");
        } else {
            System.out.println("The queue is not a palindrome.");
        }
    }
}
