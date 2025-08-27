package DSA;

class Student {
    int id;
    String name;
    double cgpa;

    Student(int i, String n, double c) {
        this.id = i;
        this.name = n;
        this.cgpa = c;

    }

    public String print() {
        return id + "," + name + "," + cgpa;
    }
}

public class StackObjectArr {
    int capacity, size, top;
    Student[] stack;

    StackObjectArr(int c) {
        capacity = c;
        stack = new Student[capacity];
        size = 0;
        top = -1;
    }

    public void peek() {
        System.out.println("The peek value of stack is" + stack[top].print());
    }

    public void push(Student val) {
        if (size == capacity) {
            System.out.println("Stack is full");
            return;
        } else {
            top = top + 1;
            stack[top] = val;
            size++;
        }

    }

    public Student pop() {
        if (top == -1) {
            System.out.println("Stack Emptu");
            return null;
        } else {
            Student value = stack[top];
            top = top - 1;
            size = size - 1;
            return value;
        }
    }

    public void print() {
        if (top == -1) {
            System.out.println("Stack is Empty");
            return;
        } else {
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i].print() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(23, "Asad", 3.4);
        Student s2 = new Student(54, "hamza", 3.2);
        Student s3 = new Student(23, "imrAN", 2.1);
        Student s4 = new Student(87, "Aryan", 3.99);
        StackObjectArr s = new StackObjectArr(5);
        s.push(s1);
        s.push(s2);
        s.push(s3);
        s.push(s4);
        s.peek();
        s.print();

        System.out.println("Top Element of THe Stack" + s.pop().print());
        s.peek();
    }
}
