public class Equillibrium {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 2, 2 };
        int sum = 0;
        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            sum -= arr[i];
            if (sum == leftSum) {
                System.out.println(i);
                break;
            }
            leftSum+=arr[i];
        }

    }

}
