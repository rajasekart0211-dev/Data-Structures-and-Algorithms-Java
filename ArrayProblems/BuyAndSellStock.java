class BuyAndSellStock{
    static int Profit(int[] arr){
        int minPrice = arr[0];
        int maxprofit = 0;

        for(int i=1; i<arr.length; i++){
            if(arr[i]<minPrice){
                minPrice = arr[i];
            }
            if(maxprofit < arr[i]-minPrice) {
                maxprofit = arr[i]-minPrice;
            }
        }
    return maxprofit;
    }
    public static void main(String[] args) {
        int[] price = {7,1,5,3,6,4};
        System.out.println(Profit(price));
    }
}