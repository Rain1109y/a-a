import java.util.Scanner;

public class C8test02 {
    public static void main(String[] args) {
        class Node{
            int val;
            Node next;
            public Node(int val) {
                this.val = val;
            }}
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        int k=scan.nextInt();
        int m=scan.nextInt();
        Node head = new Node(1);
        Node cur=head;
        for (int i = 2; i <=n ; i++) {
            cur.next=new Node(i);
            cur=cur.next;
        }
        Node tail=cur;
        tail.next=head;
//        cur=tail;
        for (int i = 1; i < k; i++) {
            cur=cur.next;
        }
        while (n-->0){
            for (int i = 1; i < m; i++) {
                cur=cur.next;
            }
            Node target=cur.next;
            System.out.println(target.val);
            cur.next=target.next;
        }
    }
}
