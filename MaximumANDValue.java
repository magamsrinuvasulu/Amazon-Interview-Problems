class MaximumANDValue{
    public int maxAND(int[] arr) {
        // code here
        int ans=0;
        for(int i=30;i>=0;i--){
            int temp=ans|(1<<i);
            int count=0;
            for(int num:arr){
                if((num&temp)==temp){
                count++;
            }
        }
        if(count>=2)
        ans=temp;
        }
        return ans;
    }
}
