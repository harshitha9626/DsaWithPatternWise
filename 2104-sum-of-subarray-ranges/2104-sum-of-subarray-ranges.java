class Solution {
    public long subArrayRanges(int[] nums) {
        int mx,mn;
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            mx=nums[i];
            mn=nums[i];
            for(int j=i;j<nums.length;j++)
            {
                mx=Math.max(mx,nums[j]);
                mn=Math.min(mn,nums[j]);
                sum=(long)sum+mx-mn;
            }
        
        }
        return sum;
    }
}