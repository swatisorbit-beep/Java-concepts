public class pattern9 {
    public static void main(String[] args) {
        int x = 5;
        int y = 5;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 9; j++) {
                if (x <= j && j <= y) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            x = x - 1;
            y = y + 1;
            System.out.println();
        }
        int a = 1;
        int b = 9;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 9; j++) {
                if (a<= j && j<= b) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            a= a + 1;
            b= b - 1;
            System.out.println();
        }
    }
}

