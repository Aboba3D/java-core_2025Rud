package lr1;

import java.util.Scanner;

public class Example14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите число: ");
        int num = in.nextInt();

        int prev = num - 1;
        int next = num + 1;
        int sum = prev + num + next;
        int fourth = sum * sum;

        System.out.println(prev + ", " + num + ", " + next + ", " + fourth);
        in.close();
    }
}