import java.util.Scanner;

public class Q3TaskScheduler {
    static class Node {
        int id, p;
        String n, d;
        Node x;
        Node(int id, String n, int p, String d) {
            this.id = id; this.n = n; this.p = p; this.d = d;
        }
    }

    static Node h, cur;

    static void ins(int pos, int id, String n, int p, String d) {
        Node z = new Node(id, n, p, d);
        if (h == null) {
            h = cur = z; z.x = z; return;
        }
        if (pos == 1) {
            Node l = h;
            while (l.x != h) l = l.x;
            z.x = h; l.x = z; h = z;
            if (cur == null) cur = h;
            return;
        }
        Node c = h;
        int i = 1;
        while (c.x != h && i < pos - 1) { c = c.x; i++; }
        z.x = c.x; c.x = z;
    }

    static void del(int id) {
        if (h == null) return;
        if (h.id == id) {
            if (h.x == h) { h = cur = null; return; }
            Node l = h;
            while (l.x != h) l = l.x;
            if (cur == h) cur = h.x;
            h = h.x; l.x = h;
            return;
        }
        Node c = h;
        do {
            if (c.x.id == id) {
                if (cur == c.x) cur = c.x.x;
                c.x = c.x.x;
                return;
            }
            c = c.x;
        } while (c != h);
    }

    static void show() {
        if (h == null) return;
        Node c = h;
        do {
            System.out.println(c.id + " " + c.n + " " + c.p + " " + c.d);
            c = c.x;
        } while (c != h);
    }

    static void search(int p) {
        if (h == null) return;
        Node c = h;
        do {
            if (c.p == p) System.out.println(c.id + " " + c.n);
            c = c.x;
        } while (c != h);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Current  4 Next  5 Show  6 Search  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) {
                System.out.print("position id name priority due: ");
                ins(s.nextInt(), s.nextInt(), s.next(), s.nextInt(), s.next());
            } else if (o == 2) del(s.nextInt());
            else if (o == 3) {
                if (cur != null) System.out.println(cur.id + " " + cur.n);
            } else if (o == 4) {
                if (cur != null) cur = cur.x;
            } else if (o == 5) show();
            else if (o == 6) search(s.nextInt());
        }
        s.close();
    }
}
