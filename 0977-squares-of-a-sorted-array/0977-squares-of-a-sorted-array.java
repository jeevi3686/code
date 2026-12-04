class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;

        int low=0;
        int high=n-1;

        int[] res=new int[n];

        for(int i=n-1;i>=0;i--){
            int a=nums[low]*nums[low];
            int b=nums[high]*nums[high];

            if(a>b){
                res[i]=a;
                low++;
            }
            else{
                res[i]=b;
                high--;
            }


        }
        return res;

        
    }
}