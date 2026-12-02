import java.util.Scanner;

public class Q5Library {
    static class Node {
        String t, a, g, id, st;
        Node n, p;
        Node(String t, String a, String g, String id, String st) {
            this.t = t; this.a = a; this.g = g; this.id = id; this.st = st;
        }
    }

    static Node h, l;

    static void ins(int pos, String t, String a, String g, String id, String st) {
        Node z = new Node(t, a, g, id, st);
        if (h == null) { h = l = z; return; }
        if (pos == 1) { z.n = h; h.p = z; h = z; return; }
        Node c = h;
        int i = 1;
        while (c.n != null && i < pos - 1) { c = c.n; i++; }
        if (c.n == null) { c.n = z; z.p = c; l = z; }
        else { z.n = c.n; c.n.p = z; c.n = z; z.p = c; }
    }

    static void del(String id) {
        Node c = h;
        while (c != null && !c.id.equalsIgnoreCase(id)) c = c.n;
        if (c == null) return;
        if (c == h) h = c.n;
        if (c == l) l = c.p;
        if (c.p != null) c.p.n = c.n;
        if (c.n != null) c.n.p = c.p;
    }

    static Node find(String k) {
        Node c = h;
        while (c != null) {
            if (c.id.equalsIgnoreCase(k) || c.t.equalsIgnoreCase(k) || c.a.equalsIgnoreCase(k)) return c;
            c = c.n;
        }
        return null;
    }

    static void show(int rev) {
        Node c = rev == 0 ? h : l;
        while (c != null) {
            System.out.println(c.id + " " + c.t + " " + c.a + " " + c.g + " " + c.st);
            c = rev == 0 ? c.n : c.p;
        }
    }

    static int count() {
        int x = 0;
        Node c = h;
        while (c != null) { x++; c = c.n; }
        return x;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Search  4 Update  5 Forward  6 Reverse  7 Count  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) ins(s.nextInt(), s.next(), s.next(), s.next(), s.next(), s.next());
            else if (o == 2) del(s.next());
            else if (o == 3) {
                Node z = find(s.next());
                if (z != null) System.out.println(z.id + " " + z.t + " " + z.a + " " + z.g + " " + z.st);
            } else if (o == 4) {
                Node z = find(s.next());
                if (z != null) z.st = s.next();
            } else if (o == 5) show(0);
            else if (o == 6) show(1);
            else if (o == 7) System.out.println(count());
        }
        s.close();
    }
}
