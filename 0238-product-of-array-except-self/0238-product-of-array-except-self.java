class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] res=new int[n];
        int pref=1;

        for(int i=0;i<n;i++){
            res[i]=pref;
            pref*=nums[i];
        }
        
        int suff=1;
        for(int j=n-1;j>=0;j--){
            res[j]*=suff;
            suff*=nums[j];
        }
        return res;
    }
}