import java.util.Scanner;
public class evenorodd {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%2==0){
            System.out.print("Even");
        }
        else if(n%2==1){
            System.out.print("Odd");
        }
    }
}
