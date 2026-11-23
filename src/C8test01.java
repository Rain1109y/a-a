import java.util.LinkedList;
import java.util.Scanner;

public class C8test01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        LinkedList<Integer> a=new LinkedList<>();
        a.add(1);a.add(2);a.add(3);a.add(4);a.add(5);
        a.add(6);a.add(7);a.add(8);a.add(9);a.add(10);
        int n=scan.nextInt();
        boolean flag=true;
        while (n-->0){
            if (flag) {System.out.println();
            flag=false;}
            int k=scan.nextInt();
            a.remove((a.indexOf(k)));
            a.addFirst(k);
            for (int i = 0; i < 10; i++) {
                System.out.print(a.get(i)+" ");
            }
            System.out.println();
        }

    }
}
