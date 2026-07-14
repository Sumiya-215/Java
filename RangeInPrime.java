import java.util.Scanner;
public class RangeInPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        boolean prime=true;
        for(int i=n;i<=m;i++){
            if(checkprime(i)){
                System.out.print(i+" ");
            }
        }
       
    }
    public static boolean checkprime(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
