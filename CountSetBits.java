class CountSetBits{
    public static int countSetBits(int n){
        int count=0;
        for(int i=0;(1<<i)<=n;i++){
            int cycle=1<<(i+1);
            int total=n+1;
            count+=(total/cycle)*(cycle/2);
            count+=Math.max(0,total%cycle-cycle/2);
        }
        return count;
    }
}