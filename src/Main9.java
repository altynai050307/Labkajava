import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        System.out.print(" ");
        int x = sc.nextInt();

        boolean found = false;

        for (String s : arr) {
            if (Integer.parseInt(s) == x) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(x + " массивтің ішінде бар.");
        } else {
            System.out.println(x + " массивтің ішінде жоқ.");
        }
    }
}
