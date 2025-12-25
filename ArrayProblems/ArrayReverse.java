import java.util.Arrays;

class ArrayReverse{
    static void reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int[] brr = {1,2,3,4,5,6,7,8,9,10};
        reverse(brr);
        System.out.println(Arrays.toString(brr));
    }
} 