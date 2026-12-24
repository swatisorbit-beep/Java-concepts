public class pattern8 {
    public static void main(String[] args) {
        int x = 1;
        int y = 9;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 9; j++) {
                if (x <= j && j <= y) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            x = x + 1;
            y = y - 1;
            System.out.println();
        }
    }
}

