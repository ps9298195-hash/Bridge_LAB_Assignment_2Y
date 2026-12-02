import java.util.ArrayList;
import java.util.Scanner;

public class Q7SocialFriends {
    static class Node {
        int id;
        String n;
        int a;
        ArrayList<Integer> f = new ArrayList<Integer>();
        Node x;
        Node(int id, String n, int a) {
            this.id = id; this.n = n; this.a = a;
        }
    }

    static Node h;

    static void add(int id, String n, int a) {
        Node z = new Node(id, n, a);
        z.x = h; h = z;
    }

    static Node find(String k) {
        Node c = h;
        while (c != null) {
            if (c.n.equalsIgnoreCase(k) || String.valueOf(c.id).equals(k)) return c;
            c = c.x;
        }
        return null;
    }

    static void connect(int a, int b) {
        Node x = find(String.valueOf(a)), y = find(String.valueOf(b));
        if (x != null && y != null) {
            if (!x.f.contains(b)) x.f.add(b);
            if (!y.f.contains(a)) y.f.add(a);
        }
    }

    static void remove(int a, int b) {
        Node x = find(String.valueOf(a)), y = find(String.valueOf(b));
        if (x != null) x.f.remove(Integer.valueOf(b));
        if (y != null) y.f.remove(Integer.valueOf(a));
    }

    static void mutual(int a, int b) {
        Node x = find(String.valueOf(a)), y = find(String.valueOf(b));
        if (x == null || y == null) return;
        for (int v : x.f) {
            if (y.f.contains(v)) System.out.print(v + " ");
        }
        System.out.println();
    }

    static void friends(int id) {
        Node x = find(String.valueOf(id));
        if (x != null) {
            for (int v : x.f) System.out.print(v + " ");
            System.out.println();
        }
    }

    static void count() {
        Node c = h;
        while (c != null) {
            System.out.println(c.id + " " + c.n + " " + c.f.size());
            c = c.x;
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add user  2 Connect  3 Remove connection  4 Mutual  5 Friends  6 Search  7 Count  0 Exit");
            int o = s.nextInt();
            if (o == 0) break;
            if (o == 1) add(s.nextInt(), s.next(), s.nextInt());
            else if (o == 2) connect(s.nextInt(), s.nextInt());
            else if (o == 3) remove(s.nextInt(), s.nextInt());
            else if (o == 4) mutual(s.nextInt(), s.nextInt());
            else if (o == 5) friends(s.nextInt());
            else if (o == 6) {
                Node z = find(s.next());
                if (z != null) System.out.println(z.id + " " + z.n + " " + z.a);
            } else if (o == 7) count();
        }
        s.close();
    }
}
