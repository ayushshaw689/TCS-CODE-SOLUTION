import java.util.*;

class CountUnique {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 7, 2, 4 };
        // int count=0;

        // for(int i=1;i<arr.length;i++){
        // if(arr[i-1]==arr[i]){
        // count++;
        // }
        // }
        // System.out.println(arr.length - count);

        // ------------- using set -------------------
        Set<Integer> set = new HashSet<>();

        for(int i =0 ; i < arr.length; i++){
            set.add(arr[i]);
        }
        System.out.println(set.size());
    }
}