import java.util.Scanner;

public class Q8TextEditor {
    static class Node {
        String v;
        Node p, n;
        Node(String v) { this.v = v; }
    }

    static Node h, l, cur;
    static int c;

    static void add(String v) {
        if (cur != null && cur.n != null) cur.n = null;
        Node z = new Node(v);
        z.p = cur;
        if (cur == null) h = z;
        else cur.n = z;
        cur = l = z;
        c++;
        while (c > 10) {
            h = h.n;
            h.p = null;
            c--;
        }
    }

    static void undo() {
        if (cur != null && cur.p != null) cur = cur.p;
    }

    static void redo() {
        if (cur != null && cur.n != null) cur = cur.n;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add  2 Undo  3 Redo  4 Show  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) add(s.nextLine().trim());
            else if (o == 2) undo();
            else if (o == 3) redo();
            else if (o == 4) System.out.println(cur == null ? "" : cur.v);
        }
        s.close();
    }
}
