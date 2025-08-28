public class butterfly_pattern {
    public static void butterflyPattern(int n){
        //printing first half:
        for(int i=1;i<=n;i++){

            //print stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //print spaces
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //print stars again
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //printing second half:
        for(int i=n;i>=1;i--){
            //print stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            //print spaces
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }

            //print stars again
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        butterflyPattern(4);
    }
}

