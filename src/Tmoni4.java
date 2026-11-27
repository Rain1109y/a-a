import java.util.Scanner;

public class Tmoni4 {
    static int checkpassword(String a){
        int count=0;
        boolean up=false;
        boolean low=false;
        boolean dig =false;
        boolean spc =false;
        for (char c:a.toCharArray()){
            if (c>'a'&&c<'z') low=true;
           else if (c>'A'&&c<'Z') up=true;
           else if (c>'0'&&c<'9') dig=true;
           else spc=true;
        }
        if (up)count++;
        if (low)count++;
        if (dig)count++;
        if (spc)count++;
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password=sc.nextLine();
        if (password.length()<8) {System.out.println("NG");
            return;
        }
        switch (checkpassword(password)){
            case 4:System.out.println("EG");break;
            case 3:System.out.println("MG");break;
            case 2:System.out.println("VG");break;
            default:System.out.println("NG");
                break;
        }
    }
}
