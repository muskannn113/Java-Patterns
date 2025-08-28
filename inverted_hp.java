public class inverted_hp {
    public static void inverted_pyramid(int rows){
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=rows-i+1;j++){
                System.out.print(j);
            }
            System.err.println();
        }
    }
    public static void main(String[] args) {
        inverted_pyramid(5);
    }
}
