package set3;

import java.util.Scanner;

public class WorkHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();
        int Y = sc.nextInt();

        int total = 4 * X + Y;

        System.out.println("Total hours = " + total);
    }
}