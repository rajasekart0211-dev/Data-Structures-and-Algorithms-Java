class FindElement{
    static int search(int[] arr, int x){
        int n=arr.length;
        if(n==0){
            return -1;
        }
        for(int i=0; i<n; i++){
            if(arr[i]==x){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] demo = {32,43,52,31,56,84,89,59,90,74};
        System.out.println(search(demo, 84));   //should return the value of index-i 
        System.out.println(search(demo, 999));  //should return value -1
    }
}