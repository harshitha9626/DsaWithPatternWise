import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[]=new boolean[101];
        for(int num:bulbs){
            arr[num]=!arr[num];
        }
        List<Integer> res=new ArrayList<>();
        for(int i=1;i<=100;i++)
        {
            if(arr[i]){
                res.add(i);
            }
        }
        return res;
    }
}