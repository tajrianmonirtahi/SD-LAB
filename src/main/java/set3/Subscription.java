package set3;

import java.util.Scanner;

public class Subscription {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int X = sc.nextInt();

        int subs = (N + 5) / 6;

        System.out.println("Total cost = " + subs * X);
    }
}