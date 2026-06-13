import java.util.Scanner;
public class Bricks {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] arr=s.split("\\s+");
        int n=Integer.parseInt(arr[0]);
        int w=Integer.parseInt(arr[1]);
        System.out.println(n/w);
    }
}
