class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
     int[] unique = new int[nums.length];
        int[] count = new int[nums.length];
        int counter=1;
        unique[0]=nums[0];
        count[0]=1;
        boolean exists = false;
        for(int i=1;i<nums.length;i++)
        {  exists=false;
            for(int j=0;j<counter;j++)
            {
                if(nums[i]==unique[j])
                {
                    exists=true;
                    count[j]++;
                }
            }
            if(!exists)
            {
               unique[counter]=nums[i];
               count[counter]++;
               counter++;
            }
        }
        
        sort(unique,count);
        int []news=new int[k];
        for(int i=0;i<k;i++)
        {
            news[i]=unique[i];
        }
        return news;
    }

    public static void sort(int[]unique, int []count)
    {
        int p1=0;
        int p2=0;
        int largepos=0;
        for(int i=0;i<count.length;i++)
        {
            int large=count[i];
            boolean b=false;
            for(int j=i+1;j<count.length;j++)
            {  p1=i;
                if(count[j]>large)
                {
                    b=true;
                    large=count[j];
                    largepos=j;
                    p2=j;
                }
            }
            if(b==true) {
                int temp = count[i];
                count[i] = large;
                count[largepos] = temp;

                int temp2 = unique[p1];
                unique[p1] = unique[p2];
                unique[p2] = temp2;

            }
        }
    }

}
