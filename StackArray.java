package DSA;

public class StackArray {
    int stack[];
    int top, capacity, size;

    StackArray(int c) {
        capacity = c;
        stack = new int[capacity];
        top = -1;
        size = 0;
    }

    public void peek() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Top Element: " + stack[top]);
        }
    }

    public void push(int value) {
        if (size == capacity) {

            System.out.println("Stack Full");
        } else {
            top++;
            stack[top] = value;
            size++;
        }
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        } else {
            int value = stack[top];
            top--;
            size--;
            return value;
        }
    }

    public void print() {
        if (top == -1) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack Elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }

    public static void separate(StackArray original, StackArray even, StackArray odd) {
        if (original.top == -1) {
            System.out.println("Original Stack is Empty");
            return;
        }

        for (int i = 0; i <= original.top; i++) {
            if (original.stack[i] % 2 == 0) {
                even.push(original.stack[i]);
            } else {
                odd.push(original.stack[i]);
            }
        }
    }

    public static void main(String[] args) {
        StackArray s = new StackArray(5);
        s.push(34);
        s.push(23);
        s.push(56);

        System.out.println("Original Stack:");
        s.print();

        System.out.println("After Pop:");
        s.pop();
        s.print();

        StackArray even = new StackArray(5);
        StackArray odd = new StackArray(5);

        separate(s, even, odd);

        System.out.println("\nEven Stack:");
        even.print();

        System.out.println("\nOdd Stack:");
        odd.print();
    }
}
