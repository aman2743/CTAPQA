package sheetal_001;

public class Multiple_repeating_Value {
    public static void main(String[] args) {
        int arr[] = {2,4,5,5,5,8,2,3,5};
        int length = arr.length;

        for (int i = 0; i <length; i++){
         int k =0;
         for (int j =0; j<length; j++){
             if (arr[i]==arr[j]){
                 k++;
             }
         }
         if (k != 1){
             System.out.print(arr[i] + " ");
         }
        }
    }
}
