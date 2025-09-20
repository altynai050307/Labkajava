import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("san: ");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("Zhup");
        } else {
            System.out.println("Tak");
        }
    }
}