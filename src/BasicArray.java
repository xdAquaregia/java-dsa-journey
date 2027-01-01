import java.util.*;
public class BasicArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int arr[] = new int[5];
//        int n = arr.length;
//        for (int i =0; i <n; i++){
//            arr[i] = sc.nextInt();
//        }
//        for (int val: arr){
//            System.out.println(val);
//        }
        int[][] arr;
        arr = new int[3][4];
        int[][] brr = {
                {1,2},{2,3},{3,4},{4,5}
                };
        int rowLength = brr.length;
        int colLength = brr[0].length;
        for(int i = 0; i < rowLength; i++){
            for(int j = 0; j < colLength; j++){
                System.out.print(brr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
