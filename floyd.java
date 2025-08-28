public class floyd {
    public static void floyd_pattern(int rows){
        int num=1;
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num+ " ");
                num++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        floyd_pattern(5);
    }
}
