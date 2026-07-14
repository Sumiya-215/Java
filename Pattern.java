public class Pattern {
    public static void main(String[] args) {
        pattern1(4);
        pattern2(4);
        pattern3(4);
        pattern4(5);
        pattern5(5);
        pattern6(5);
        pattern7(5);
        pattern8(5);
        pattern9(5);
        pattern10(5);
        pattern11(5);
    }
    public static void pattern1(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern2(int n){
        for(int row=1;row<=n;row++){
            for(int col=1;col<=row;col++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern3(int n){
        for(int row=1;row<=n;row++){
            for(int col=1;col<=n-row+1;col++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern4(int n){
        for(int row=1;row<=n;row++){
            for(int col=1;col<=row;col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern5(int n){
        for(int row=1;row<=2*n-1;row++){
            if(row>n){
                for(int col1=1;col1<=2*n-row;col1++){
                    System.out.print("*"+" ");
                }
            }
            else{
                for(int col2=row-1;col2>=0;col2--){
                    System.out.print("*"+" ");
                }
            }
            System.out.println();

        }
        System.out.println();
    }
    public static void pattern6(int n){
        for(int row=1;row<=n;row++){
            //space
            for(int col1=1;col1<=n-row;col1++){
                System.out.print(" "+" ");
            }
            //star
            for(int col2=1;col2<=row;col2++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern7(int n){
        for(int row=1;row<=n;row++){
            //space
            for(int col1=1;col1<=row-1;col1++){
                System.out.print(" "+" ");
            }
            for(int col2=1;col2<=n-row+1;col2++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern8(int n){
        for(int row=1;row<=n;row++){
            //space
            for(int col1=1;col1<=n-row;col1++){
                System.out.print(" "+" ");
            }
            for(int col2=1;col2<=2*row-1;col2++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern9(int n){
        for(int row=1;row<=n;row++){
            //space
            for(int col1=1;col1<=row-1;col1++){
                System.out.print(" "+" ");
            }
            //star
            for(int col2=1;col2<=2*(n-row)+1;col2++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern10(int n){
        for(int row=1;row<=n;row++){
            //space
            for(int col1=1;col1<=n-row;col1++){
                System.out.print(" "+" ");
            }
            //star
            for(int col2=1;col2<=row;col2++){
                System.out.print("* "+"  ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void pattern11(int n){
    for(int row=1;row<=n;row++){
        //space
        for(int col1=1;col1<=row-1;col1++){
            System.out.print(" "+" ");
        }
        for(int col2=1;col2<=n-row+1;col2++){
            System.out.print("* "+"  ");
        }
        System.out.println();
    }
    System.out.println();
    }
}
