public class more_patterns {
    public static void pattern1(int rows) {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void pattern2(int rows) {
        for (int i = 0; i < rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static int fact(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i; // result = result * i;
        }
        return result;
    }

    public static void pattern3(int rows) {
        for (int i = 0; i < rows; i++) {
            for(int j=0;j< rows-i;j++){
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                int num=fact(i)/(fact(j)*fact(i-j));
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
    public static void pattern4(int rows){
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                if(j==rows-i-1 || i==0 ||j==0||i==rows-1||j==rows-1 ||i==j){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern5(int rows){
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<rows;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern6(int rows){
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<rows;j++){
                if(i==0||j==0||i==rows-1||j==rows-1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
               
            }
            System.out.println();
            
        }
    }
    public static void pattern7(int rows){
        for(int i=0;i<rows;i++){
            for(int j=0;j<rows;j++){
                if(i==j||j==0||i==4){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern8(int rows){
        for(int i=0;i<rows;i++){
            for(int j=0;j<(rows*2)-1;j++){
                if(j==rows-i-1||j==rows+i-1||i==rows-1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void pattern9(int rows){
        
    }
    public static void main(String[] args) {
        pattern1(4);
        pattern2(5);
        pattern3(4);
        pattern4(5);
        pattern5(5);
        pattern6(5);
        pattern7(5);
        pattern8(5);
        pattern9(5);

    }
}
