package CodingTest6thApr;

import java.util.Scanner;

public class Factorial {
    static int calculateFact(int num){

        if(num == 0 || num == 1) return 1;

        return num* calculateFact(num-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        System.out.println( calculateFact(n));

    }
}
