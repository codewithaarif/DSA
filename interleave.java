public class interleave {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int arr1[] = new int[10];


        int idx = arr1.length/2;
        int index = 0;
        for(int i = 0 ; i < idx; i++){
            arr1[index++] = arr[i];
            arr1[index++] = arr[idx + i];
        }
        
        for(int i = 0 ; i < arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }
    }
}
