class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int low=0;
        int high =1;
        int res=0;

        while(high<n){
            if(nums[high]==nums[high-1]){
                high++;
            }
            else{
                nums[low+1]=nums[high];
                low++;
                high++;
                res++;
            }
        }
        return res+1;


        
    }
}