package IBM_TEST_SERIES;
import java.util.ArrayList;
import java.util.Scanner;
//Input format: The first line contains any 2 positive numbers separated by space.
//Output format:
//Print the HCF of given two numbers.
//Sample Input:
//70 15
//Sample Output:
//5

public class FindHCF {

    static int findHcf(int a, int b){
        while(b != 0){
            int temp = b;
            b = a%b;

            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers");

        int a = sc.nextInt();
        int b = sc.nextInt();

        int result = findHcf(a,b);
        System.out.println("The result is: "+result);

    }
}
