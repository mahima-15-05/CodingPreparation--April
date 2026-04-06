package CodingTest6thApr;
import java.util.Scanner;

public class NumRev {

    static int reverse(int num){
        int ans = 0;

        while(num !=0){
            int temp = num%10;
            ans = ans*10 + temp;
            num = num/10;
        }




        return ans;

    }

    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        System.out.println(reverse(num));
    }
}
