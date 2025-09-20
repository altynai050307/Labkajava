import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Zhol engiz: ");
        String text = input.nextLine();

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
                    ch == 'ә' || ch == 'ө' || ch == 'ү' || ch == 'і' || ch == 'ұ' || ch == 'ы' ||
                    ch == 'Ә' || ch == 'Ө' || ch == 'Ү' || ch == 'І' || ch == 'Ұ' || ch == 'Ы') {
                count++;
            }
        }

        System.out.println("dausty aripterdin sany " + count);
    }
}