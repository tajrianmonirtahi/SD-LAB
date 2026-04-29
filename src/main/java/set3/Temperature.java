package set3;

import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        if(Math.max(A, C) <= B)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}