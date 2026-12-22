import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        int freq[]=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;

        }
        List<Integer> list=new ArrayList<>();
        for(int f:freq){
            if(f>0)
            {
                list.add(f);
            }
        }
        Collections.sort(list);
        int distinct=list.size();
        int deletions=0;
        for(int i=0;i<distinct-k;i++)
        {
            deletions+=list.get(i);
        }
        return deletions;

}
}