import java.util.Scanner;

public class Q1StudentRecords {
    static class Node {
        int r;
        String n;
        int a;
        char g;
        Node x;
        Node(int r, String n, int a, char g) {
            this.r = r;
            this.n = n;
            this.a = a;
            this.g = g;
        }
    }

    static Node h;

    static void ins(int p, int r, String n, int a, char g) {
        Node z = new Node(r, n, a, g);
        if (h == null || p == 1) {
            z.x = h;
            h = z;
            return;
        }
        Node c = h;
        int i = 1;
        while (c.x != null && i < p - 1) {
            c = c.x;
            i++;
        }
        z.x = c.x;
        c.x = z;
    }

    static void del(int r) {
        if (h == null) return;
        if (h.r == r) {
            h = h.x;
            return;
        }
        Node c = h;
        while (c.x != null && c.x.r != r) c = c.x;
        if (c.x != null) c.x = c.x.x;
    }

    static Node find(int r) {
        Node c = h;
        while (c != null) {
            if (c.r == r) return c;
            c = c.x;
        }
        return null;
    }

    static void show() {
        Node c = h;
        while (c != null) {
            System.out.println(c.r + " " + c.n + " " + c.a + " " + c.g);
            c = c.x;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Delete  3 Search  4 Show  5 Update  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) {
                System.out.print("position: ");
                int p = s.nextInt();
                System.out.print("roll name age grade: ");
                ins(p, s.nextInt(), s.next(), s.nextInt(), s.next().charAt(0));
            } else if (o == 2) {
                del(s.nextInt());
            } else if (o == 3) {
                Node z = find(s.nextInt());
                System.out.println(z == null ? "Not found" : z.r + " " + z.n + " " + z.a + " " + z.g);
            } else if (o == 4) {
                show();
            } else if (o == 5) {
                Node z = find(s.nextInt());
                if (z != null) z.g = s.next().charAt(0);
            }
        }
        s.close();
    }
}
