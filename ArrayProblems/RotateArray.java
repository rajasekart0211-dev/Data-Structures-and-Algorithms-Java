import java.util.Arrays;

class RotateArray{
    static void rotate(int[] arr,int k){
        k %= arr.length;
        reverse(arr,0,arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr, k, arr.length-1);
    }

    static void reverse(int[] arr,int start,int end){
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
        rotate(brr,6);
        System.out.println(Arrays.toString(brr)); //should return [5, 6, 7, 8, 9, 10, 1, 2, 3, 4]
    }
} 