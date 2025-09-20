import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("N:");
        int N = input.nextInt();

        int sum = 0;

        for (int i = 1; i <= N; i++) {
            sum = sum + i;
        }

        System.out.println("kosyndysy: " + sum);
    }
}