class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n =nums.length;
        int res=1000000;
        int low=0;
        int high=0;
        int sum=0;

        while(high<n){
            sum+=nums[high];
            while(sum>=target){
                
                res=Math.min(res,high-low+1);
                sum=sum-nums[low];
                low++;
            }
            high++;
        }
        if(res==1000000){
            return 0;
        }
        return res;
        
    }
}