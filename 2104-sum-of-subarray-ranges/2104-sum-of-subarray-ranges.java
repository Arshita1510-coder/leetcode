class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int i=0;i<n;i++){
            int maxi=nums[i],mini=nums[i];
            for(int j=i;j<n;j++){
                maxi=Math.max(nums[j],maxi);
                mini=Math.min(nums[j],mini);
                total+=(maxi-mini);
            }
        }
        return total;

    }
}