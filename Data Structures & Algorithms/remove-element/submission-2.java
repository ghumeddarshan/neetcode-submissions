class Solution {
    public int removeElement(int[] nums, int val) {
        int [] nums2 = new int[nums.length];
        int count=0; int l=0;
        for (int num : nums) {
            if (num != val) {
                nums2[l] = num;
                count++;
                l++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=nums2[i];
        }
        return count;
    }
}