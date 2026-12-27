class Solution {
    public boolean hasDuplicate(int[] nums) {
        //select one element check with every another item
        // brute force
        //time complexity : 0(n^2)
        for(int i = 0; i < nums.length;i++ ){
            int sum =0;
            for(int k = 0; k < nums.length;k++ ){
                

                if(nums[i] == nums[k]){
                    sum++;}
                if(sum >= 2)
                    {return true;}
                }
                
            }
        return false;}

    }
