package DSA;

public class arrayPractise {

    int arr[];
    int position;

    arrayPractise() {
        arr = new int[15];
        position = 0;
    }

    void inserAtEnd(int value) {
        if (position != 15) {
            arr[position] = value;
            position++;
        } else {
            System.out.println("Array is Full");
        }
    }

    void display() {
        for (int i = 0; i < position; i++) {
            System.out.println(arr[i]);
        }
    }

    void insertatStart(int value) {
        for (int i = position; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = value;
        position++;
    }

    int search(int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }

    void delete(int value) {
        int indx = -1;
        for (int i = 0; i < position; i++) {
            if (arr[i] == value) {
                indx = i;
                break;
            }
        }
        if (indx != -1) {
            for (int i = indx; i < position - 1; i++) {
                arr[i] = arr[i + 1];
            }
            position--;
            System.out.println("Value delted sucessfully ");
        } else {
            System.out.println("Value not found");
        }
    }

    void updateValue(int oldvalue, int newValue) {
        int indx = search(oldvalue);
        arr[indx] = newValue;

    }

    void EvenNumber() {

    }

    public static void main(String[] args) {
        arrayPractise p = new arrayPractise();
        p.inserAtEnd(96);
        p.inserAtEnd(63);
        p.inserAtEnd(53);
        p.inserAtEnd(13);
        p.insertatStart(34);
        p.insertatStart(34);
        p.insertatStart(34);
        p.display();
        int a = p.search(53);
        System.out.println("The value found in this index here         " + a);
        p.delete(96);
        p.updateValue(53, 1122);
        p.display();

    }
}
