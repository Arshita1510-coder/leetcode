class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int slargest=-1;
        for(char c:s.toCharArray()){
          if(c>='0'&&c<='9'){
            int d=c-'0';
            if(d>largest){
                slargest=largest;
                largest=d;
            }else if(d<largest&&d>slargest){
                slargest=d;
            }
          }
        }
        return slargest;
    }
}