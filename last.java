package DSA;

import lib.oop.finalprep;

public class last {
    public static void main(String[] args) {
        last l1 = new last();
        shop s1 = new shop(76, "Rice");
        shop s2 = new shop(5, "Ghee");
        shop s3 = new shop(4, "Oil");
        shop s4 = new shop(2, "Chils");
        l1.Enqueue(s1);
        l1.Enqueue(s2);
        l1.Enqueue(s3);
        l1.Enqueue(s4);
        l1.printRecord();

        l1.searchProdut("oil");
    }

    Qnode f = null;
    Qnode r = null;
    int count = 0;
    public void Enqueue(shop s) {
        Qnode n = new Qnode(s);
        if (f == null) {
            f = n;
            r = n;
        } else {
            r.next = n;
            r = n;
        }
        count++;
    }


    public shop Dequeue() {
        if (f == null) {
            System.out.println("Empty");
            return null;
        } else {
            shop curr = f.data;
            f = f.next;
            if (f == null) {
                r = null;
            }
            return curr;
        }
    }

    public void printRecord() {
        if (f == null) {
            System.out.println("Queue is Empty");
            return;
        } else {
            Qnode curret = f;
            while (curret != null) {
                System.out.println(curret.data.displaydata());
                curret = curret.next;
            }
            System.out.println("Total number of Product is here   " + count);
        }
    }

    public void searchProdut(String n) {
        if (f == null) {
            System.out.println("Queue Is Empty");
            return;
        } else {
            Qnode cur = f;
            boolean found = false;
            while (cur != null) {
                if (cur.data.equals(n)) {
                    System.out.println("Product Found  " + cur.data.displaydata());
                    found = true;
                    break;
                }
                cur = cur.next;
            }
            if (!found) {
                System.out.println("Product not found");
            }
        }
    }
}

class shop {
    int id;
    String pnam;

    shop(int i, String p) {
        this.id = i;
        this.pnam = p;
    }

    public String displaydata() {
        return id + pnam;
    }

}

class Qnode {
    shop data;
    Qnode next;

    Qnode(shop d) {
        data = d;
        next = null;
    }

}
