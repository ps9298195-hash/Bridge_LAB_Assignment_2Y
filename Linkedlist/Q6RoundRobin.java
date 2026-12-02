import java.util.Scanner;
import java.util.ArrayList;

public class Q6RoundRobin {
    static class Node {
        int id, b, r, pr, tat, wt;
        Node x;
        Node(int id, int b, int pr) {
            this.id = id; this.b = b; this.r = b; this.pr = pr;
        }
    }

    static Node h, cur;

    static void add(int id, int b, int pr) {
        Node z = new Node(id, b, pr);
        if (h == null) { h = cur = z; z.x = z; return; }
        Node c = h;
        while (c.x != h) c = c.x;
        c.x = z; z.x = h;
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
            System.out.println(c.id + " burst=" + c.b + " remain=" + c.r);
            c = c.x;
        } while (c != h);
    }

    static void run(int q) {
        int time = 0;
        ArrayList<Node> a = new ArrayList<Node>();
        Node c = h;
        if (c != null) {
            do { a.add(c); c = c.x; } while (c != h);
        }
        while (h != null) {
            Node z = cur;
            int e = Math.min(q, z.r);
            z.r -= e;
            time += e;
            System.out.println("PID " + z.id + " executed " + e);
            if (z.r == 0) {
                z.tat = time;
                z.wt = z.tat - z.b;
                del(z.id);
            } else if (cur != null) {
                cur = cur.x;
            }
            show();
        }
        int wt = 0, tat = 0;
        for (Node z : a) {
            wt += z.wt;
            tat += z.tat;
        }
        if (!a.isEmpty()) {
            System.out.println("Average waiting time: " + (double) wt / a.size());
            System.out.println("Average turn-around time: " + (double) tat / a.size());
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Run  4 Show  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) add(s.nextInt(), s.nextInt(), s.nextInt());
            else if (o == 2) del(s.nextInt());
            else if (o == 3) run(s.nextInt());
            else if (o == 4) show();
        }
        s.close();
    }
}
