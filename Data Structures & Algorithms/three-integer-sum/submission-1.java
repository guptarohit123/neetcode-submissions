class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if(nums == null || nums.length == 0) {
            return res;
        }      
        Arrays.sort(nums);  
        for(int i = 0; i < nums.length ; i++) {
            if(i > 0 && nums[i] == nums[i-1]) {
                continue;
            }

            int target = -nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            while(j < k) {
               int sum = nums[j] + nums[k];
                if(sum == target)  {                   
                    res.add(List.of(nums[i] , nums[j] ,nums[k]));
                    j++;
                    k--;
                    while(j < k && nums[j] == nums[j - 1]) {
                      j++;
                    }
                } else if(sum < target) {
                    j++;                
                } else {
                    k--;                    
                }
            }
        }

        return res;
    }
}
