class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int[] res = new int[nums.length];
        //prefix
        int prefixProduct = 1;
        for(int i = 0 ; i < nums.length; i++) {
            if(i == 0) {
                prefix[i] = prefixProduct;
                continue;
            }
            prefixProduct *= nums[i - 1];
            prefix[i] = prefixProduct;
        }
        //suffix
        int suffixProduct = 1;
        for(int i = nums.length - 1; i >=0; i--) {
            if(i == nums.length - 1) {
                suffix[i] = suffixProduct;
                continue;
            }
            suffixProduct *= nums[i+1];
            suffix[i] = suffixProduct;
        }
        for(int i = 0; i < res.length; i++) {
            res[i] = prefix[i] * suffix[i];
        }
        return res;
    }
}  
