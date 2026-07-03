import java.util.*;
public class ThreePointShot {
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String arr[]=s.split("\\s+");
        int x=Integer.parseInt(arr[0]);
        int y=Integer.parseInt(arr[1]);
        int small=x<y?x:y;
        int big=x>y?x:y;
        if((small+3)>big)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}
