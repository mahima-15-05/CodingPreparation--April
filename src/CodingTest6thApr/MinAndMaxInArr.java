package CodingTest6thApr;

public class MinAndMaxInArr {
    public static void main(String[] args) {
        int[] arr = new int[]{102,204,13,44,785,6,337,18};

        int max = arr[0];
        int min = arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i]> max){
                max = arr[i];
            }else if(arr[i]< min){
                min = arr[i];
            }
        }


        System.out.println("Minimum:  "+min);
        System.out.println("Maximum:  "+max);
    }
}
