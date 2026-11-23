import java.util.Scanner;
public class C8test1 {
    public static void main(String[] args) {
         class Node{
            int val;
            Node next;
            public Node(int val) {
                this.val = val;
            }}
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        Node head = new Node(1);
         Node cur=head;
        for (int i = 2; i <11 ; i++) {
            cur.next=new Node(i);
            cur=cur.next;
        }
       while (n-->0){
           int x=scan.nextInt();
           if (head.val!=x){
               Node pre=head;
               while (pre.next.val!=x){
                  pre=pre.next;
               }
               Node target =pre.next;
               pre.next=target.next;
               target.next=head;
               head=target;
           }
           for (Node p = head; p !=null; p=p.next) {
               System.out.print(p.val+" ");
           }
           System.out.println();
         }

    }
}
