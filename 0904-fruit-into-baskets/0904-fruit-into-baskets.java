class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int low=0;
        int res=-1;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int high=0;high<n;high++){
            int number = fruits[high];
            map.put(number,map.getOrDefault(number,0)+1);

            if(map.size()>2){
                int leftnumber=fruits[low];
                map.put(leftnumber,map.get(leftnumber)-1);
                if(map.get(leftnumber)==0){
                    map.remove(leftnumber);
                }
                low++;
            }
            else{
                int length=high-low+1;
                res=Math.max(res,length);
            }
        }
        return res;
        
    }
}