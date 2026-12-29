class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        if(nums.length==1) return 1;
        Arrays.sort(nums);
        int largest=0;
        int longest=1;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]==nums[i+1]) continue;
            if(nums[i]+1==nums[i+1])
            {
                longest++;
            }
            else
            {
                if(longest>largest) {
                    largest = longest;
                    longest=1;
                }
                else
                {
                    longest=1;
                }
            }
        }
        if(longest>largest){ largest=longest;}
        return largest;

    }
}
