class ReArrange{
    public int[] reArrange(int[] arr) {
        // code here
        int even=0,odd=1;
        while(even<arr.length&&odd<arr.length){
            if(arr[even]%2==0){
                even+=2;
            }else if(arr[odd]%2!=0){
                odd+=2;
            }else{
                int temp=arr[even];
                arr[even]=arr[odd];
                arr[odd]=temp;
            }
        }
        return arr;
    }
}