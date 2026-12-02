import java.util.Scanner;

public class Q4Inventory {
    static class Node {
        String n, id;
        int q;
        double p;
        Node x;
        Node(String n, String id, int q, double p) {
            this.n = n; this.id = id; this.q = q; this.p = p;
        }
    }

    static Node h;

    static void ins(int pos, String n, String id, int q, double p) {
        Node z = new Node(n, id, q, p);
        if (pos == 1 || h == null) { z.x = h; h = z; return; }
        Node c = h;
        int i = 1;
        while (c.x != null && i < pos - 1) { c = c.x; i++; }
        z.x = c.x; c.x = z;
    }

    static Node find(String k) {
        Node c = h;
        while (c != null) {
            if (c.id.equalsIgnoreCase(k) || c.n.equalsIgnoreCase(k)) return c;
            c = c.x;
        }
        return null;
    }

    static void del(String id) {
        if (h == null) return;
        if (h.id.equalsIgnoreCase(id)) { h = h.x; return; }
        Node c = h;
        while (c.x != null && !c.x.id.equalsIgnoreCase(id)) c = c.x;
        if (c.x != null) c.x = c.x.x;
    }

    static void show() {
        Node c = h;
        while (c != null) {
            System.out.println(c.n + " " + c.id + " " + c.q + " " + c.p);
            c = c.x;
        }
    }

    static double value() {
        double v = 0;
        Node c = h;
        while (c != null) { v += c.q * c.p; c = c.x; }
        return v;
    }

    static void sort(boolean name, boolean asc) {
        if (h == null) return;
        for (Node i = h; i != null; i = i.x) {
            for (Node j = i.x; j != null; j = j.x) {
                boolean swap = name
                    ? i.n.compareToIgnoreCase(j.n) > 0
                    : i.p > j.p;
                if (!asc) swap = name ? i.n.compareToIgnoreCase(j.n) < 0 : i.p < j.p;
                if (swap) {
                    String tn = i.n, ti = i.id;
                    int tq = i.q;
                    double tp = i.p;
                    i.n = j.n; i.id = j.id; i.q = j.q; i.p = j.p;
                    j.n = tn; j.id = ti; j.q = tq; j.p = tp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Update  4 Search  5 Value  6 Sort  7 Show  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) {
                ins(s.nextInt(), s.next(), s.next(), s.nextInt(), s.nextDouble());
            } else if (o == 2) del(s.next());
            else if (o == 3) {
                Node z = find(s.next());
                if (z != null) z.q = s.nextInt();
            } else if (o == 4) {
                Node z = find(s.next());
                if (z != null) System.out.println(z.n + " " + z.id + " " + z.q + " " + z.p);
            } else if (o == 5) System.out.println(value());
            else if (o == 6) sort(s.nextInt() == 1, s.nextInt() == 1);
            else if (o == 7) show();
        }
        s.close();
    }
}
