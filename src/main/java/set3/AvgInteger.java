package set3;


import java.util.Scanner;

public class AvgInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int C = sc.nextInt();

        if((A + C) % 2 == 0)
            System.out.println("Yes, B = " + (A + C) / 2);
        else
            System.out.println("No integer B exists");
    }
}