class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prefix=1;
        int postfix=1;
        int []prd=new int[nums.length];
        int i=0; int j=nums.length-1;
        prd[i]=prefix;
        i++;
        prd[nums.length-1]=postfix; j--;
//        while(i<nums.length)
        for (int k=1;k<prd.length;k++)
        {
            prefix=prefix*nums[k-1];
            prd[k]=prefix;
//            System.out.println(prd[k]);
        }
        for (int k=nums.length-2;k>=0;k--)
        {
            postfix = postfix * nums[k + 1];
            prd[k] = prd[k] * postfix;
//            System.out.println(prd[k]);
        }
 return prd;
    }
}  
