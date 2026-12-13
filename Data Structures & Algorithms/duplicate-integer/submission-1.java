class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> map=new HashSet<>();
        int length=0;
       length=map.size();
        for(int i:nums){
            map.add(i);
            if(map.size()==length)return true;

            length=map.size();

        }
        return false;
    }
}