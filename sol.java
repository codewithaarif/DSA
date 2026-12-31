import java.util.*;
public class sol {
    public static void main(String[] args) {
        int arr1 [] = {1,1,1,1,1};
        int arr2[] = {0,0,0,0,0};

        int arr[] = new int[10];

        int count = 0;
        for(int i = 0; i< arr1.length; i++){
            arr[count++] = arr1[i];
            arr[count++] = arr2[i];
        }

        for(int j = 0; j< arr.length; j++){
            System.out.print(arr[j] + " ");
        }
    }
}
