import java.util.Arrays;

class NthLargestElement{
    static int largestElement(int[] arr,int n){
        Arrays.sort(arr);
        n = arr.length - n;
        return arr[n];
    }

    public static void main(String[] args) {
        int[] a = {15,73,95,30,606};
        System.out.println(largestElement(a, 3));
    }
}