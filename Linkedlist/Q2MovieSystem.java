import java.util.Scanner;

public class Q2MovieSystem {
    static class Node {
        String t, d;
        int y;
        double r;
        Node n, p;
        Node(String t, String d, int y, double r) {
            this.t = t; this.d = d; this.y = y; this.r = r;
        }
    }

    static Node h, l;

    static void ins(int pos, String t, String d, int y, double r) {
        Node z = new Node(t, d, y, r);
        if (h == null) {
            h = l = z;
            return;
        }
        if (pos == 1) {
            z.n = h; h.p = z; h = z; return;
        }
        Node c = h;
        int i = 1;
        while (c.n != null && i < pos - 1) { c = c.n; i++; }
        if (c.n == null) {
            c.n = z; z.p = c; l = z;
        } else {
            z.n = c.n; c.n.p = z; c.n = z; z.p = c;
        }
    }

    static void del(String t) {
        Node c = h;
        while (c != null && !c.t.equalsIgnoreCase(t)) c = c.n;
        if (c == null) return;
        if (c == h) h = c.n;
        if (c == l) l = c.p;
        if (c.p != null) c.p.n = c.n;
        if (c.n != null) c.n.p = c.p;
    }

    static void show(int rev) {
        Node c = rev == 0 ? h : l;
        while (c != null) {
            System.out.println(c.t + " " + c.d + " " + c.y + " " + c.r);
            c = rev == 0 ? c.n : c.p;
        }
    }

    static void search(String q) {
        Node c = h;
        while (c != null) {
            if (c.d.equalsIgnoreCase(q) || String.valueOf(c.r).equals(q))
                System.out.println(c.t + " " + c.d + " " + c.y + " " + c.r);
            c = c.n;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Search  4 Forward  5 Reverse  6 Update  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) {
                System.out.print("position title director year rating: ");
                ins(s.nextInt(), s.next(), s.next(), s.nextInt(), s.nextDouble());
            } else if (o == 2) {
                del(s.next());
            } else if (o == 3) {
                search(s.next());
            } else if (o == 4) {
                show(0);
            } else if (o == 5) {
                show(1);
            } else if (o == 6) {
                String t = s.next();
                Node c = h;
                while (c != null && !c.t.equalsIgnoreCase(t)) c = c.n;
                if (c != null) c.r = s.nextDouble();
            }
        }
        s.close();
    }
}
