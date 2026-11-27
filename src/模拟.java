import java.util.Scanner;

public class 模拟 {
    static int asn(int a,int k){
        int b=a;
        while (k-->0){
            a=a*10+b;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a=scan.nextInt();
        if (a%2==0){
            int ans=0;boolean flag=true;
            for (int k=1;k<=a-1;k+=2){
                ans+=asn(a,k);
                if (flag) {System.out.print(asn(a, k)+"+");
                flag=false;}
               else if (k==a-1) System.out.print(asn(a, k)+"=");
               else System.out.print(asn(a, k)+"+");
            }
            System.out.print(ans);
        }
        else {
            int ans=0;boolean flag=true;
            for (int k=0;k<=a-1;k+=2){
                ans+=asn(a,k);
                if (flag) {System.out.print(asn(a, k)+"+");
                    flag=false;}
                else if (k==a-1) System.out.print(asn(a, k)+"=");
                else System.out.print(asn(a, k)+"+");
            }
            System.out.print(ans);

        }
    }
}
