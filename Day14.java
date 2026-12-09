import java.util.Stack;
class Day14 {
    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();
    public void enqueue(int x) {
        stack1.push(x);
    }
    public int dequeue() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        if (stack2.isEmpty()) {
            return -1;
        }
        return stack2.pop();
    }
    public int peek() {
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        if (stack2.isEmpty()) {
            return -1;
        }
        return stack2.peek();
    }
    public boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }
    public static void main(String[] args) {
        Day14 q = new Day14();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Front Element: " + q.peek());
        System.out.println("Removed Element: " + q.dequeue());
        System.out.println("Front Element: " + q.peek());
        System.out.println("Removed Element: " + q.dequeue());
        System.out.println("Is Queue Empty: " + q.isEmpty());
    }
}
