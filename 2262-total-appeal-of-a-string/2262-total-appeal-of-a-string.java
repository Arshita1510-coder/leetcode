class Solution {
    public long appealSum(String s) {
        long ans=0;
        long pos=0;
        int[]last=new int[26];
        Arrays.fill(last,-1);
        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            pos-=last[c]+1;
            last[c]=i;
            pos+=last[c]+1;
            ans+=pos;
        }
        return ans;
    }
}