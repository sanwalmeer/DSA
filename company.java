package DSA;

public class company {
    public static void main(String[] args) {

    }
}

class employ {
    int id;
    String nam;

    employ(int i, String n) {
        this.id = i;
        this.nam = n;
    }

    public String display() {
        return id + nam;
    }
}

class qNode {
    employ data;
    qNode next;

    qNode(employ d) {
        data = d;
        next = null;
    }
}

class Qll {
    qNode fr = null;
    qNode rar = null;
}