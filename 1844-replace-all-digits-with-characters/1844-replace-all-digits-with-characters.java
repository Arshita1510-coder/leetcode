class Solution {
    public String replaceDigits(String s) {
        char[]x=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            x[i]=(char)(x[i-1]+(x[i]-'0'));


        }
        return new String(x);
    }
}