import java.util.*;

public class SortStackRecursion {

    static void insertSorted(Stack<Integer> s, int x) {
        if (s.isEmpty() || x >= s.peek()) {
            s.push(x);
            return;
        }

        int temp = s.pop();
        insertSorted(s, x);
        s.push(temp);
    }

    static void sortStack(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }

        int x = s.pop();

        sortStack(s);

        insertSorted(s, x);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        s.push(30);
        s.push(10);
        s.push(40);
        s.push(20);

        sortStack(s);

        System.out.println("Sorted Stack: " + s);
    }
}