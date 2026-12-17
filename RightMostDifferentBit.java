class RightMostDifferentBit{
    public static int posOfRightMostDiffBit(int m, int n) {
        // code here
        int x=m^n;
        if(x==0)
        return -1;
        return Integer.numberOfTrailingZeros(x)+1;
    }
}
