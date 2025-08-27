package DSA;

public class qArray {
    int front, rare, capactity;
    int[] q;

    qArray(int c) {
        front = 0;
        rare = -1;
        capactity = c;
        q = new int[capactity];
    }

    public void Enqueue(int val) {
        if (rare == (capactity - 1)) {
            System.out.println("Queue Empty");
        }
        if (front == -1) {
            front = -1;
            front = front + 1;
            rare = rare + 1;
            q[rare] = val;
        }
    }

    public void print() {
        if (front == 0) {
            System.out.println("Queue Empty");
            return;
        } else {
            for (int i = 0; i <= rare; i++) {
                System.out.println(q[i] + ",");
            }
        }
    }

    public static void main(String[] args) {
        qArray q = new qArray(5);
        q.Enqueue(34);
        q.Enqueue(43);
        q.Enqueue(22);
        q.Enqueue(54);
        q.print();
    }
}
