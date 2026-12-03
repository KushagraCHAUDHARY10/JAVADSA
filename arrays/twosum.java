//1. TWO SUM

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                if(nums[i]+nums[j]==target)
                    return new int[]{i,j};
            }
        }
        return new int[]{};
    }
}

//Using 2 pointers and extra arr
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[][] arr = new int[n][2];
        for(int i=0; i<n; i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }
        Arrays.sort(arr,(a,b)-> Integer.compare(a[0], b[0]));

        int left = 0;
        int right = n-1;

        while(left<right){
            if(arr[left][0]+arr[right][0] == target)
                return new int[]{arr[left][1], arr[right][1]};
            else if(arr[left][0]+arr[right][0] < target)
                left++;
            else
                right--;
        }
        return new int[]{};
    }
}