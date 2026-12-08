
 class 2256 {
     public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long leftSum=0;
        long minDiff=Long.MAX_VALUE;
        int bestIndex=0;
        long rightSum=0;
        for(int i:nums){
            rightSum+=i;
        }
        for(int j=0;j<n;j++){
            leftSum+=nums[j];
            rightSum-=nums[j];
            long leftAvg=leftSum/(j+1);
            long rightAvg=(j==n-1)?0:rightSum/(n-j-1);
            long diff=Math.abs(leftAvg-rightAvg);
            if(diff<minDiff){
                minDiff=diff;
                bestIndex=j;
            }
        }
        return bestIndex;
    }
    
}
