public class palindromic_pttrn {
    public static void palindromicPattern(int n){
        //Outer Loop
        for(int i=1;i<=n;i++){
            //print spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //print descending pattern part
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            //print ascending pattern part
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        palindromicPattern(5);
    }
}
