package DSA;

public class Pro {
    int id;
    String name;

    Pro(int i, String n) {
        this.id = i;
        this.name = n;
    }

    public String display() {
        return id + name;
    }
}

class QueueNode {
    Pro data;
    QueueNode next;

    QueueNode(Pro p) {
        data = p;
        next = null;
    }
}

class QueueLL {
    QueueNode rare = null;
    QueueNode front = null;

    public void enq(Pro pp) {
        QueueNode q1 = new QueueNode(pp);
        if (front == null) {
            front = q1;
            rare = q1;
        } else {
            rare.next = q1;
            rare = q1;
        }
    }

    public static void main(String[] args) {
        QueueLL l1 = new QueueLL();
        Pro p1 = new Pro(23, "Sanwal");
        // l1.enq(p1);
        l1.printDetailedd();
        l1.deQue();

    }

    public Pro deQue() {
        if (front == null) {
            System.out.println("Queue is Empty");
            return null;
        }
        Pro pobject = front.data;
        front = front.next;
        if (front == null) {
            rare = null;
        }
        return pobject;
    }

    public void printDetailedd() {
        if (front == null) {
            System.out.println("Queue is Empty");
        } else {

            QueueNode currrrrent = front;
            while (currrrrent != null) {
                System.out.println(currrrrent.data.display());
                currrrrent = currrrrent.next;

            }
        }
    }
}
