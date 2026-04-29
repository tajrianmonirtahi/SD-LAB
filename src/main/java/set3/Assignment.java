package set3;

import java.util.Scanner;

public class Assignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();

        if(X + 3 <= 10)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}
