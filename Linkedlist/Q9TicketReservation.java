import java.util.Scanner;

public class Q9TicketReservation {
    static class Node {
        int id;
        String cn, mn, seat, time;
        Node x;
        Node(int id, String cn, String mn, String seat, String time) {
            this.id = id; this.cn = cn; this.mn = mn; this.seat = seat; this.time = time;
        }
    }

    static Node h;

    static void add(int id, String cn, String mn, String seat, String time) {
        Node z = new Node(id, cn, mn, seat, time);
        if (h == null) { h = z; z.x = h; return; }
        Node c = h;
        while (c.x != h) c = c.x;
        c.x = z; z.x = h;
    }

    static void del(int id) {
        if (h == null) return;
        if (h.id == id) {
            if (h.x == h) { h = null; return; }
            Node l = h;
            while (l.x != h) l = l.x;
            h = h.x; l.x = h;
            return;
        }
        Node c = h;
        do {
            if (c.x.id == id) { c.x = c.x.x; return; }
            c = c.x;
        } while (c != h);
    }

    static void show() {
        if (h == null) return;
        Node c = h;
        do {
            System.out.println(c.id + " " + c.cn + " " + c.mn + " " + c.seat + " " + c.time);
            c = c.x;
        } while (c != h);
    }

    static void search(String k) {
        if (h == null) return;
        Node c = h;
        do {
            if (c.cn.equalsIgnoreCase(k) || c.mn.equalsIgnoreCase(k))
                System.out.println(c.id + " " + c.cn + " " + c.mn + " " + c.seat + " " + c.time);
            c = c.x;
        } while (c != h);
    }

    static int count() {
        if (h == null) return 0;
        int n = 0;
        Node c = h;
        do { n++; c = c.x; } while (c != h);
        return n;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Remove  3 Show  4 Search  5 Count  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) add(s.nextInt(), s.next(), s.next(), s.next(), s.next());
            else if (o == 2) del(s.nextInt());
            else if (o == 3) show();
            else if (o == 4) search(s.next());
            else if (o == 5) System.out.println(count());
        }
        s.close();
    }
}
