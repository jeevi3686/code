class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n =nums.length;
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0;i<n-2;i++){
            int low=i+1;
            int high=n-1;
            int find=-nums[i];

            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            while(low<high){
                int sum=nums[low]+nums[high];

                if(sum==find){
                    res.add(Arrays.asList(nums[i],nums[low],nums[high]));
                    low++;
                    high--;

                    while(low<high && nums[low]==nums[low-1]){
                        low++;
                    }
                    while(low<high && nums[high]==nums[high+1]){
                        high--;
                    }
                }
                else if(sum>find){
                    high--;
                }
                else{
                    low++;
                }
            }
            
        }
        return res;

        
    }
}