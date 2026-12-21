class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        boolean b=false;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums.length;j++)
            {
                if(nums[i]==nums[j] && abs(i-j)<=k && i!=j)
                {
                    b=true;
                }
            }
        }
        return b;
    }
    public int abs(int n)
    {
        int k=0;
        if(n<0) k=n+(-2*n);
        if(n>0) k=n;
        return k;
    }
}