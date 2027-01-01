class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       int best = 0;
       int current = 0;

       for(int i = 0;i<nums.length;i++){
        if(nums[i]==1){
            current++;
        }else{
            current = 0;
        }
        best = Math.max(best,current);
       } 
       return best;
    }
}