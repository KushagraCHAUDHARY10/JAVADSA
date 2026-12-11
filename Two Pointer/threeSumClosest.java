//16. 3Sum Closest
//You are given an integer array nums of length n and an integer target. Find three integers at distinct indices in nums such that the sum is closest to target.
//Return the sum of the three integers. You may assume that each input would have exactly one solution.

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        int closest = nums[0]+nums[1]+nums[2];
        for(int i = 0; i<n-2; i++){
            int j=i+1;
            int k=n-1;
            while(j<k){
                int curr_closest = nums[i]+nums[j]+nums[k];
                if(Math.abs(target - curr_closest) < Math.abs(target - closest))
                    closest = curr_closest;
                if(curr_closest<target)
                    j++;
                else if(curr_closest>target)
                    k--;
                else
                    return curr_closest;
            }
        }
        return closest;
    }
}