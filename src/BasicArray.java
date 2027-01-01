import java.util.*;
public class BasicArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        int n = arr.length;
        for (int i =0; i <n; i++){
            arr[i] = sc.nextInt();
        }
        for (int val: arr){
            System.out.println(val);
        }
    }
}
