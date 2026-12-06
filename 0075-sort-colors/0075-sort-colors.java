class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int countzero=0;
        int countone=0;
        int counttwo=0;
        

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                countzero++;
            }
            else if(nums[i]==1){
                countone++;
            }
            else{
                counttwo++;
            }
        }
        int index=0;
        for(int i =0;i<countzero;i++){
            nums[index++]=0;
        }
        for(int i =0;i<countone;i++){
            nums[index++]=1;
        }
        for(int i =0;i<counttwo;i++){
            nums[index++]=2;
        }
        
    }
}