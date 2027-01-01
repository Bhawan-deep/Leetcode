class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int start=k-1;
        int end=cardPoints.length-1;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }
        int max=sum;
        while(start>=0){
            sum+=cardPoints[end];
            sum-=cardPoints[start];
            max=Math.max(sum,max);
            end--;
            start--;
            
        }
        return max;
        
    }
}