import java.util.Arrays;
class Selection{
    public static void sort(int[] arr){
        for(int i = 0; i<arr.length; i++){
            int minIndex = i;
            for(int j=i+1; j<arr.length; j++){
                if (arr[j]<arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
    public static void main(String[] args) {
        int[] a= {1,10,25,64,42,4,3,6,23};
        sort(a);
        System.out.println(Arrays.toString(a));
    }
}