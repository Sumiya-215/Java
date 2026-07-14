import java.util.Scanner;
public class userinput {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a=sc.nextInt();
       String s=sc.next();
       double b=sc.nextDouble();
       System.out.println(a);
       System.out.println(s);
       System.out.println(b);
       sc.close();
   } 
}
