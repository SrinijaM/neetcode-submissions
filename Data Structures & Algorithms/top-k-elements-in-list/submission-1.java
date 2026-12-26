class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer,Integer> map=new HashMap<>();

        //Creating map with frequecies
        for(int i:nums){

            if(map.get(i)!=null)
            map.put(i,map.get(i)+1);
            else
            map.put(i,1);
        }

        //Each number can be nums.length times max frequent
        List<Integer>[] bucket = new List[nums.length + 1];

        //Dividing into buckets - no sorting
        for(int i:map.keySet()){
            int freq=map.get(i);

           if(bucket[freq]==null)
            bucket[freq]=new ArrayList<>();
            bucket[freq].add(i);
        }

        int[] res= new int[k];
        int index=0;
        for(int i=bucket.length-1;i>0;i--){
            if(bucket[i]!=null){

                for(int num:bucket[i]){
                    res[index++]=num;

                    if(index==k)return res;
                }
            }
        }

        return res;
    }
}
