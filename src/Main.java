import java.util.*;

public class Main {
//1
    static void task1(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            ArrayList<Integer> line = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                line.add(sc.nextInt());
            }
            lines.add(line);
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            try {
                System.out.println(lines.get(x - 1).get(y - 1));
            } catch (Exception e) {
                System.out.println("ERROR!");
            }
        }
    }

//2
    static void task2(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String type = sc.next();

            if (type.equals("Insert")) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                list.add(x, y);
            } else {
                int x = sc.nextInt();
                list.remove(x);
            }
        }

        for (int num : list) System.out.print(num + " ");
        System.out.println();
    }
//3
    static void task3(Scanner sc) {
        int n = sc.nextInt();
        Deque<Integer> shelf = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();

            if (type == 1) shelf.addFirst(sc.nextInt());
            else if (type == 2) shelf.addLast(sc.nextInt());
            else if (type == 3) System.out.println(shelf.removeFirst());
            else System.out.println(shelf.removeLast());
        }
    }

    static void insertAtBottom(Stack<Integer> s, int x) {
        if (s.isEmpty()) {
            s.push(x);
            return;
        }
        int top = s.pop();
        insertAtBottom(s, x);
        s.push(top);
    }

    static void reverseStack(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int top = s.pop();
        reverseStack(s);
        insertAtBottom(s, top);
    }
//4
    static void task4() {
        Stack<Integer> s = new Stack<>();
        s.push(9);
        s.push(1);
        s.push(3);
        s.push(5);
        s.push(7);

        reverseStack(s);

        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
        System.out.println();
    }

    static int countStudents(int[] students, int[] samsas) {
        Queue<Integer> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();

        for (int x : students) q.add(x);
        for (int i = samsas.length - 1; i >= 0; i--) st.push(samsas[i]);

        int count = 0;

        while (!q.isEmpty() && count < q.size()) {
            if (q.peek().equals(st.peek())) {
                q.poll();
                st.pop();
                count = 0;
            } else {
                q.add(q.poll());
                count++;
            }
        }

        return q.size();
    }
//5
    static void task5() {
        int[] students = {1,1,0,0};
        int[] samsas = {0,1,0,1};
        System.out.println(countStudents(students, samsas));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        task1(sc);
        task2(sc);
        task3(sc);
        task4();
        task5();

        sc.close();
    }
}