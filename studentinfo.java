package DSA;

public class studentinfo {
    private String name;
    private int rolno;
    private float marks1, marks2, marks3;
    private float totalmarks, percentage;

    studentinfo() {
        name = "Not assigned";
        rolno = 0;
        marks1 = 0;
        marks2 = 0;
        marks3 = 0;
        totalmarks = 0;
        percentage = 0;
    }

    studentinfo(String n, int r, float m1, float m2, float m3) {
        this.name = n;
        this.rolno = r;
        this.marks1 = m1;
        this.marks2 = m2;
        this.marks3 = m3;
    }

    public void calculateResult() {
        totalmarks = marks1 + marks2 + marks3;
        percentage = (totalmarks / 300) * 100;
    }

    public void displayResult() {
        System.out.println("Student Name : " + name);
        System.out.println("Student Roll No : " + rolno);
        System.out.println("Subject 1 Marks : " + marks1);
        System.out.println("Subject 2 Marks : " + marks2);
        System.out.println("Subject 3 Marks : " + marks3);
        System.out.println("Total Marks : " + totalmarks);
        System.out.println("Percentage : " + percentage + "%");
    }
}

class test {
    public static void main(String[] args) {
        studentinfo s = new studentinfo();
        s.calculateResult();
        s.displayResult();

        System.out.println();

        studentinfo s1 = new studentinfo("Ali", 156, 80, 70, 90);
        s1.calculateResult();
        s1.displayResult();
    }
}
