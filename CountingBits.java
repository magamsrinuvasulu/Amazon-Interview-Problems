class CountingBits{
    public int[] countBits(int n) {
        int[] rev=new int[n+1];
        for(int i=1;i<=n;i++){
            rev[i]=rev[i>>1]+(i&1);
        }
        return rev;
    }
}