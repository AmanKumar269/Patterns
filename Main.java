import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = 4;
        int x = 0;
        int y=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(x+" ");
                int n3=x+y;
                x=y;
                y=n3;


            }
            System.out.println();
        }
    }
}