class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(sb.length()>0){
                char x=sb.charAt(sb.length()-1);
                int d=Math.abs(x-c);
                if(d==1||d==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }




            }
            sb.append(c);
        }
        return sb.toString();
    }
}