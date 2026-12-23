class Solution {
    public long appealSum(String s) {
        
        long ans=0;
        long sum=0;
        int last[]=new int[26];
        Arrays.fill(last,-1);
        for(int i=0;i<s.length();i++)
        {
            int ch=s.charAt(i)-'a';
            sum+=i-last[ch];
            ans=ans+sum;
            last[ch]=i;            
        }
        return ans;

    }
}