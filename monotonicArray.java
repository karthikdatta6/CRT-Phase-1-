class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean in = true;
        boolean d = true;
        
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                d = false;
            }
            if(nums[i]>nums[i+1]){
                in = false;
            }
        }

        return d||in;
    }
}
