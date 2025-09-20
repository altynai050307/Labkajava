import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("birinshi san: ");
        int a = input.nextInt();

        System.out.print("ekinshi san: ");
        int b = input.nextInt();

        int min;
        if (a < b) {
            min = a;
        } else {
            min = b;
        }
        System.out.println("2 sannyn kishisi: " + min);
    }
}


