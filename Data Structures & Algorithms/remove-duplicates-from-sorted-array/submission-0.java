class Solution {
    public int removeDuplicates(int[] nums) {
        
        int []unique=new int[nums.length];
        int counter=0;
        int a=0;
        int b=0;
        for(int i=1;i<nums.length;i++)
        {
            a=nums[i-1];
            b=nums[i];
            if(a-b>0 || a-b<0) {unique[counter]=a; counter++;}
        }
        unique[counter]=nums[nums.length-1];
        for(int i=0;i<unique.length;i++)
        {
            nums[i]=unique[i];
        }
        return counter+1;
    }
}