class Solution {
    public void sortColors(int[] nums) {
      int C0=0;
         int C1=0;
         int C2=0;
         for(int i=0;i<nums.length;i++)
         {
             if(nums[i]==0) C0++;
             if(nums[i]==1) C1++;
             if(nums[i]==2) C2++;
         }
         for(int i=nums.length-1;i>=nums.length-C2;i--)
         {
             nums[i]=2;
         }
         for(int i=nums.length-C2-1;i>=nums.length-(C2+C1);i--)
         {
             nums[i]=1;
         }
         for(int i=0;i<C0;i++)
         {
             nums[i]=0;
         }
    }
}