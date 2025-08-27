package DSA;

class StudentLL {
    int id;
    String name;
    double cgpa;

    StudentLL(int i, String n, double c) {
        this.id = i;
        this.name = n;
        this.cgpa = c;

    }

    public String print() {
        return id + "," + name + "," + cgpa;
    }
}

class Nodeee {
    StudentLL data;
    Nodeee next;

    Nodeee(StudentLL d) {
        data = d;
        next = null;
    }

}

public class StackobjectLL {
    Nodeee top = null;

    public void push(StudentLL obj) {
        Nodeee n = new Nodeee(obj);
        if (top == null) {
            top = n;
        } else {
            n.next = top;
            top = n;
        }
    }

    public void peek() {
        System.out.println("Top value is " + top.data.print());
    }

    public void print() {
        if (top == null) {
            System.out.println("Nothing for print");
        } else {
            Nodeee current = top;
            while (current != null) {
                System.out.println(current.data.print());
                current = current.next;
            }
        }
    }

    public StudentLL pop() {
        if (top == null) {
            System.out.println("Empty");
            return null;
        } else {
            StudentLL value = top.data;
            top = top.next;
            return value;
        }
    }

    public static void main(String[] args) {
        StudentLL s = new StudentLL(32, "Imran khan", 3.9);
        StudentLL s1 = new StudentLL(11, "Trump", 2.4);

        StackobjectLL obj = new StackobjectLL();
        obj.push(s1);
        obj.push(s);
        obj.peek();
        obj.print();
    }
}
