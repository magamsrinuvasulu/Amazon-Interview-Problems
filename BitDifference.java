class BitDifference{
    public static int countBitsFlip(int a, int b) {
        // code here
        int count=0;
        int x=a^b;
        while(x>0){
            count++;
            x=x&(x-1);
        }
        return count;
    }
}
