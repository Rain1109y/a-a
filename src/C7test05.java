import java.util.LinkedList;
import java.util.Scanner;

public class C7test05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a=scan.nextLine();
        String b=scan.nextLine();
        LinkedList<Integer> arr=new LinkedList<>();
        for (int i = 0; i <a.length() ; i++) {
             if (a.charAt(i)!=b.charAt(i))  arr.add(i);
        }
        int ans=0;
        for (int i = 0; i <arr.size(); i+=2) {
            ans+=arr.get(i+1)-arr.get(i);
        }
        System.out.println(ans);

    }
}
