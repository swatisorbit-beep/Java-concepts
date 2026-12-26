import java.sql.SQLOutput;

public class pattern11 {
    public static void main(String[] args) {
        for (int k = 1; k <= 5; k++) {
            for (int i = 1; i <= k; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int k = 1; k <= 4; k++) {
            for (int i = 4; i >= k; i--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}