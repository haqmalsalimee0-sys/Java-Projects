package week10and11;

public class StackOfIntegers {
    private int[] elements;
    private int size;

    public StackOfIntegers() {
        elements = new int[16];
    }

    public void push(int value) {
        elements[size] = value;
        size++;
    }

    public int pop() {
        size--;
        return elements[size];
    }

    public int peek() {
        return elements[size - 1];
    }

    public boolean empty() {
        return size == 0;
    }

    public static void main(String[] args) {
        StackOfIntegers stack = new StackOfIntegers();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        while (!stack.empty()) {
            System.out.println(stack.pop());
        }
    }
}