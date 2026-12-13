class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int low=0;
        int res=-1;
        HashMap<Character,Integer> map = new HashMap<>();

        for(int high=0;high<n;high++){
            char ch = s.charAt(high);
            map.put(ch,map.getOrDefault(ch,0)+1);
            int length = high-low+1;
            int max = Collections.max(map.values());
            int diff=length-max;

            while(diff>k){
                char leftchar=s.charAt(low);
                map.put(leftchar,map.get(leftchar)-1);
                if(map.get(leftchar)==0){
                    map.remove(leftchar);
                }
                low++;
                length=high-low+1;
                max= Collections.max(map.values());
                diff=length-max;
            }
            res=Math.max(res,high-low+1);
        }
        return res;
        
    }
}