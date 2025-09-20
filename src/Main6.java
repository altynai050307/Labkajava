import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("zhol engiz: ");
        String text = input.nextLine();

        StringBuilder sb = new StringBuilder(text);
        sb.reverse();

        System.out.println("keri zhol: " + sb);
    }
}