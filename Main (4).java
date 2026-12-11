class FindComplement{
    public int findComplement(int num) {
        String s=Integer.toBinaryString(num);
        int ans=0;
        for(char ch:s.toCharArray()){
            ans=ans*2+(ch=='0'?1:0);
        }
        return ans;
    }
}