import java.util.Stack;

public class SortStackUsingRecursion {

    static void insert(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) {
            s.push(x);
            return;
        }

        int temp = s.pop();

        insert(s, x);

        s.push(temp);
    }

    static void sort(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }

        int x = s.pop();

        sort(s);

        insert(s, x);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        s.push(30);
        s.push(10);
        s.push(40);
        s.push(20);

        sort(s);

        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}