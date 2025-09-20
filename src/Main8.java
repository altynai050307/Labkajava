import java.util.Scanner;

public class Main8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        int sum = 0;
        for (String s : arr) {
            sum += Integer.parseInt(s);
        }

        System.out.println(" " + sum);
    }
}