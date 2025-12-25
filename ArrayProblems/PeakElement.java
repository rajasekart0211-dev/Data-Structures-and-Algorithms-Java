class PeakElement{

    static int peak(int[] arr){
        int n = arr.length;
        if(n==0)return-1;

        int maxElement = arr[0];
        int maxIndex = 0;

        for(int i=1; i<n; i++){
            if(arr[i]>maxElement){
                maxElement = arr[i];
                maxIndex=i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        int[] arr = {30,70,60,100,31,78,93,84};

        System.out.println(peak(arr)); //should retun the index value of 3
    }
}