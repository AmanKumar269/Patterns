public class Pattern33 {
    public static void main(String[] args) {
        int n= 5;
        for(int i=1;i<=n;i++){
            for(int x=1;x<=i;x++){
                System.out.print("* ");
            }
            for(int y=1;y<=2*(n-i)-1;y++){
                System.out.print("  ");
            }
            for(int j = 1;j<=i;j++){
                if(j<n) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
        for(int i =4;i>=0;i--){
            for(int x=1;x<=i;x++){
                System.out.print("* ");
            }
            for(int y=1;y<=2*(n-i)-1;y++){
                System.out.print("  ");
            }
            for(int j = 1;j<=i;j++){
                if(j<n) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
