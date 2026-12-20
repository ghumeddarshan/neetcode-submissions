class Solution {
    public int majorityElement(int[] nums) {
          if (nums.length == 1) return nums[0];
        else {
            int[] storenum = new int[nums.length];
            int[] storecount = new int[nums.length];
            storenum[0] = nums[0];
            int storenumcounter=1;
            storecount[0]=1;
            for (int i=1; i<nums.length; i++)
            {
                boolean b=false;
                for (int x = 0; x < storenum.length; x++) {
                     if(nums[i]==storenum[x])
                     {
                         storecount[x]++;
                         b=true;
                
                     }
                }
                if(b==false)
                {
                    storenum[storenumcounter]=nums[i];
                    storecount[storenumcounter]++;
                    storenumcounter++;
                }
            }
            int great=storecount[0];
            int index=0;
            for(int z=1;z<storecount.length;z++)
            {
                if(storecount[z]>great)
                {
                    great=storecount[z];
                    index=z;
                }
            }
            return storenum[index];
        }
    }
}