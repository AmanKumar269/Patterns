public class Pattern40 {
    public static void main(String[] args) {
        int n = 5;
        int a=1;
        int b=2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            a=i;
            for(int k=1;k<=i;k++){

                System.out.print(a+" ");
                a--;

            }
            for(int l=2;l<=i;l++){
                System.out.print(b+ " ");
                b++;
            }
            b=2;
            System.out.println();
        }
    }
}
