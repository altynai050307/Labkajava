import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("N: ");
        int N = input.nextInt();

        long fact = 1;

        for (int i = 1; i <= N; i++) {
            fact = fact * i;
        }

        System.out.println(N + fact);
    }
}