class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length == 1 && nums[0] == 0) return;
        // for(int i=0; i<nums.length; i++){
        //     if(nums[i] == 0){
        //         for(int j = i+1; j<nums.length; j++){
        //             if(nums[j]!=0){
        //                 int tmp = nums[i];
        //                 nums[i] = nums[j];
        //                 nums[j] = tmp;
        //                 break;
        //             }
        //         }
                
        //     }
        // }
        int i = 0;
        for(int j = 0; j <nums.length; j++){
            if(nums[j]!=0){
                int tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
                i++;
            }
        }
    }
}