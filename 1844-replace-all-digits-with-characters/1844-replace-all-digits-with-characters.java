class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i=i+2){
            char prev=sb.charAt(i-1);
            int shift=s.charAt(i)-'0';
            sb.setCharAt(i,(char)(prev+shift));
        }
        return sb.toString();
    }
}