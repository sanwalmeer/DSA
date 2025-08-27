package DSA;

public class Array {
    int array[];
    int position;

    Array() {
        array = new int[20];
        position = 0;
    }

    void insertAtEnd(int val) {
        if (position < array.length) {
            array[position] = val;
            position++;
        } else {
            System.out.println("Array full");
        }
    }

    void display() {
        for (int i = 0; i < position; i++) {
            System.out.println(array[i]);
        }
    }

    int EvenNumber() {
        int count = 0;
        for (int i = 0; i < position; i++) {
            if (array[i] % 2 == 0) {
                System.out.println("Even Number is found " + array[i]);
                count++;
            } else {
                System.out.println("Even Number Not Found");
            }
        }
        return count;
    }

    int search(int v) {

        for (int i = 0; i < position; i++) {
            if (array[i] == v) {
                System.out.println("value found" + i);
                return i;
            }
        }
        return -1;
    }

    int updateValue(int ov, int nv) {
        int indx = search(ov);
        if (indx != -1) {

            array[indx] = nv;
            System.out.println("THis value is updated " + indx);
            return indx;
        } else {
            return -1;
        }
    }

    void delete(int val) {
        int indx = search(val);
        for (int i = indx; i < position; i++) {
            array[i] = array[i + 1];
        }
        position--;
    }

    public static void main(String[] args) {
        Array a = new Array();
        a.insertAtEnd(34);
        a.insertAtEnd(22);
        a.insertAtEnd(90);
        a.insertAtEnd(23);
        a.insertAtEnd(34);
        // a.EvenNumber();
        // a.search(22);
        // a.updateValue(90, 1122);
        a.delete(90);
        a.display();
    }
}