package DSA;

public class studentModelclassArrayExm {
    int id;
    String name;
    double cgpa;

    studentModelclassArrayExm(int i, String n, double c) {
        this.id = i;
        this.name = n;
        this.cgpa = c;
    }

    void display() {
        System.out.println("Student ID   " + id);
        System.out.println("Student Name   " + name);
        System.out.println("Student CGPA   " + cgpa);
    }
}

class studentfunction {
    studentModelclassArrayExm[] sArray = new studentModelclassArrayExm[10];
    int position = 0;

    void insertAtend(studentModelclassArrayExm s) {
        if (position < sArray.length) {
            sArray[position] = s;
            position++;
        } else {
            System.out.println("Array is Full");
        }
    }

    void insertAtStart(studentModelclassArrayExm s) {
        if (position < sArray.length) {
            for (int i = position; i > 0; i--) {
                sArray[i] = sArray[i - 1];
            }
            sArray[0] = s;
            position++;
        } else {
            System.out.println("Array is Full");
        }
    }

    void delete(studentModelclassArrayExm objToDelete) {
        for (int i = 0; i < position; i++) {
            if (sArray[i].equals(objToDelete)) {
                for (int j = i; j < position - 1; j++) {
                    sArray[j] = sArray[j + 1]; // shift
                }

                sArray[position - 1] = null;
                position--;
                break;
            }
        }
    }

    void display() {
        for (int i = 0; i < position; i++) {
            sArray[i].display();
        }
    }
}

class MAin {
    public static void main(String[] args) {
        studentfunction sm = new studentfunction();
        studentModelclassArrayExm s1 = new studentModelclassArrayExm(12, "khansa", 3.2);
        studentModelclassArrayExm s2 = new studentModelclassArrayExm(14, "Hmmad", 2.5);
        studentModelclassArrayExm s3 = new studentModelclassArrayExm(13, "Sanwal", 3.8);
        studentModelclassArrayExm s4 = new studentModelclassArrayExm(10, "Amna", 2.3);
        sm.insertAtend(s1);
        sm.insertAtend(s2);
        sm.insertAtend(s3);
        sm.insertAtStart(s4);
        sm.delete(s1);
        sm.display();
    }
}