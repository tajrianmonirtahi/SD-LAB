package set3;

import java.util.Scanner;

public class Candy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int X = sc.nextInt();

        int need = N - X;

        if(need <= 0)
            System.out.println(0);
        else
            System.out.println((need + 3) / 4);
    }
}