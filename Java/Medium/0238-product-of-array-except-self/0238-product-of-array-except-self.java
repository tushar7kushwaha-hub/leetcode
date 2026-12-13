class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int pro = 1;
        for(int i=0;i<nums.length;i++){
            prefix[i] = pro;
            pro*=nums[i];
        }
        int revPro =1;
        for(int i=nums.length-1;i>=0;i--){
            prefix[i]*=revPro;
            revPro *= nums[i];
        }
        return prefix;
    }
}