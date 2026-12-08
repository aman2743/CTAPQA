package sheetal_001;

public class Non_Repating_Char {
    public static void main(String[] args) {

      //  char arr[] = {'s', 'w', 's', 's', 'i'};
        int arr []= {1,4,5,6,4,3,6,8};
        int length = arr.length;

        for (int i = 0; i < length; i++) {
            int k = 0;
            for (int j = 0; j < length; j++) {
                if (arr[i] == arr[j]) {
                    k++;
                }
            }
                if (k == 1) {
                    System.out.println(arr[i]);
                }
            }

        }
    }
