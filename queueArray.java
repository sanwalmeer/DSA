package DSA;

public class queueArray {
    int front, rear, capacity;
    int[] queue;

    queueArray(int c) {
        front = -1;
        rear = -1;
        capacity = c;
        queue = new int[c];
    }

    void Enqueue(int value) {
        if (rear == (capacity - 1)) {
            System.out.println("Queue Full");
            return;
        }
        if (front == -1) {
            front = 0;
        }
        rear++;
        queue[rear] = value;
    }

    public int Dequeue() {
        if (front == -1) {
            System.out.println("Queue Empty");
            return -1;
        } else {
            int val = queue[front];
            front++;
            if (front > rear) {
                front = -1;
                rear = -1;
            }
            return val;
        }
    }

    void print() {
        if (front == -1) {
            System.out.println("Queue Empty");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        queueArray qq = new queueArray(10);
        qq.Enqueue(23);
        qq.Enqueue(43);
        qq.Enqueue(56);
        qq.Enqueue(21);
        qq.print();

        System.out.println("Dequeued: " + qq.Dequeue());
        qq.print();
    }
}
