
public class ChocolateConvery {
    public static void main(String[] args) {
        int[] arr = { 5, 0, 3, 0, 0, 5, 7 };
        // int[] arr2 = new int[arr.length];
        // int count = 0;

        // for (int i = arr.length - 1; i >= 0; i--) {
        // if (arr[i] != 0) {
        // arr2[count++] = arr[i];

        // }

        // }
        // System.out.println(Arrays.toString(arr2));

        
// ---------------Without Creating New Array ----------------
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }
        for (int i = count + 1; i < arr.length; i++) {
            arr[i] = 0;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }

}
