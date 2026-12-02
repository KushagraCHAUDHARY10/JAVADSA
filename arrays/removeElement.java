27. Remove Element
Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. 
Then return the number of elements in nums which are not equal to val. Consider the number of elements in nums which are not equal to val be k, to get accepted, 
you need to do the following things: Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining 
elements of nums are not important as well as the size of nums. Return k.


class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        int j = nums.length -1;

        while(i<=j){
            if(nums[i]==val){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j--;
            }
            else
                i++;
        }
        return i;
        
        //int n = nums.length; (wrong)
		//int nonVal_Count=0;
		//for(int i=0; i<n; i++){
		    //if(nums[i]!=0)
			//nonVal_Count++;
		//}
		//for(int i=0, j=n-1; i<n && j>=0; i++){
		    //if(nums[i]==val){
			//if(nums[j]==val)
			    //j--;
			//int temp = nums[j];
			//nums[j]=nums[i];
			//nums[i]=temp;
			//j--;
			//if(j==nonVal_Count)
			    //break;
		    //}
		//}
		//int k = nonVal_Count;
	//return k;
    }
}