package CodingTest6thApr;

import java.util.Scanner;

public class ReverseArray {

    static void reverse(int[] arr){
        for(int i=0; i<10/2; i++){
            int temp = arr[i];
            arr[i] = arr[10-1-i];
            arr[10-1-i] = temp;

        }

        System.out.println("Reversed array");
        for(int i=0; i<10; i++){
            System.out.print(arr[i]+"  ");
        }


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[10];

        for(int i=0; i<10; i++){
            if(sc.hasNextInt()){
                arr[i] = sc.nextInt();
            }else{
                System.out.println("Enter only integer");
                sc.next();
            }
        }


        reverse(arr);



    }
}
