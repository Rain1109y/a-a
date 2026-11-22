import java.util.Scanner;

public class C7test04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a=scan.nextLine();
        char[] charArray = a.toCharArray();
        int[] a1=new int[27];
        for (int i = 0; i < charArray.length; i++) {
            a1[charArray[i]-97]++;
        }
        int max=a1[0],maxi=0;
        for (int i = 1; i < 27; i++) {
            if (a1[i]>max){
                max=a1[i];
                maxi=i;
            }
        }
        System.out.println((char) (maxi + 97));
        System.out.println(max);
    }
}
