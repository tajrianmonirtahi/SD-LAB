package set3;

import java.util.Scanner;

public class AvgCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        if((A + B) / 2.0 > C)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}
