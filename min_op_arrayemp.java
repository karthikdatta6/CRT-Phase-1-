class Solution {
    public int minOperations(int[] nums){

        Map<Integer,Integer>mp = new HashMap<>();

        for(int i:nums){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }

        int c = 0;

        for(Map.Entry<Integer,Integer>entry:mp.entrySet()){
            int t = entry.getValue();

            if(t==1){
                return -1;

            }

            c += t/3;
            if(t%3!=0){
                c++;
            }


        }

       return c;
    }
}
