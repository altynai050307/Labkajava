import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println();
        String[] arr = sc.nextLine().split(" ");

        int max = Integer.MIN_VALUE;
        for (String s : arr) {
            int num = Integer.parseInt(s);
            if (num > max) max = num;
        }

        System.out.println("" + max);
    }
}