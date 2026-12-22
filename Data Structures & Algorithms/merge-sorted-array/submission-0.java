class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int []end=new int[nums1.length];
        int i=0;
        int j=0;
        int k=0;
        while(i<(nums1.length- nums2.length) && j<nums2.length)
        {
            if(nums1[i]<=nums2[j])
            {
                end[k]=nums1[i];
                i++;
                k++;
            }
            if(nums1[i]>nums2[j])
            {
                end[k]=nums2[j];
                j++;
                k++;
            }
        }
        while(i<(nums1.length-nums2.length))
        {
            end[k]=nums1[i];
            i++;k++;
        }
        while(j<nums2.length)
        {
            end[k]=nums2[j];
            j++;k++;
        }
        for(int z=0;z<nums1.length;z++)
        {
            nums1[z]=end[z];
        }
    }
}