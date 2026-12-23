class Solution {
    public int singleNumber(int[] nums) {
        //your code goes here
        int result=0;
        for(int i:nums){
            result^=i;
        }
        return result;
    }
}
