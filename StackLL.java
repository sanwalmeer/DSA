package DSA;

class Nodee {
    int data;
    Nodee next;

    Nodee(int d) {
        data = d;
        next = null;
    }
}

public class StackLL {
    Nodee top = null;

    public void push(int value) {
        Nodee newNode = new Nodee(value);
        newNode.next = top;
        top = newNode;
    }

    public int pop() {
        if (top == null) {
            System.out.println("Stack is Empty");
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value;
    }

    public void print() {
        if (top == null) {
            System.out.println("Nothing to Print");
        } else {
            Nodee currentNode = top;
            while (currentNode != null) {
                System.out.println(currentNode.data);
                currentNode = currentNode.next;
            }
        }
    }

    public void peek() {
        if (top == null) {
            System.out.println("LL is empty");
        } else {
            System.out.println("Top Value " + top.data);
        }
    }

    public static void main(String[] args) {
        StackLL s = new StackLL();
        s.push(24);
        s.push(54);
        s.push(76);
        s.push(11);
        System.out.println("Popped: " + s.pop());
        s.peek();
        s.print();
    }
}
