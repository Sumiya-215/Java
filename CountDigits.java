public class CountDigits {
    public static void main(String[] args) {
        int n=123456;
        int count=0;
        while(n>0){
            int a=n%10;
            count++;
            n/=10;
        }
        System.out.print(count);
    }
}
