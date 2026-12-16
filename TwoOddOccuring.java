class TwoOddOccuring{
    ArrayList<Integer> twoOddNum(int[] arr) {
        // code here
        int xor=0;
        for(int num:arr){
            xor^=num;
        }
        int setBit=xor&-xor;
        int a=0,b=0;
        for(int num:arr){
            if((num&setBit)!=0)
            a^=num;
            else
            b^=num;
        }
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(Math.max(a,b));
        ans.add(Math.min(b,a));
        return ans;
    }
}
