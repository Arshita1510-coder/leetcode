class Solution {
    public List<String> addOperators(String num, int target) {
        List<String>result=new ArrayList<>();
        helper(num,target,0,0,0,"",result);
        return result;
        
    }
    private void helper(String num,int target,int index,long currValue,long prev,String expression,List<String>result){
        if(index==num.length()){
            if(currValue==target){
                result.add(expression);

            }
            return;
        }
        for(int i=index;i<num.length();i++){
            if(i>index&&num.charAt(index)=='0'){
                break;
            }
            String part=num.substring(index,i+1);
            long value=Long.parseLong(part);
            if(index==0){
                helper(num,target,i+1,value,value,part,result);
            }else{
                helper(num,target,i+1,currValue+value,value,expression+"+"+part,result);
                helper(num,target,i+1,currValue-value,-value,expression+"-"+part,result);
                helper(num,target,i+1,currValue-prev+(prev*value),prev*value,expression+"*"+part,result);
            }
        }
    }
}