public class Pattern22 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            int num=1;
            for(int j=1;j<=n;j++){
                if(j==1||j==5||i==j||i+j==6){
                    System.out.print(num + "  ");
                }
                else{
                    System.out.print("   ");
                }
                num++;
            }
            System.out.println( );
        }
    }
}
