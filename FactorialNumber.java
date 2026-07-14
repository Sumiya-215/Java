public class FactorialNumber {
    public static void main(String[] args) {
        int n=5;
        int count=1;
        for(int i=5;i>=1;i--){
            count*=i;
        }
        System.out.println(count);
        System.out.println(factorial(6));
    }
    public static int factorial(int n){
        if(n==0) return 1;
        if(n==1) return 1;
        return n*factorial(n-1);
    }
}
