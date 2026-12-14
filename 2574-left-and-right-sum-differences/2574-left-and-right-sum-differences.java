class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] leftSum = new int[n];
        int[] rightSum = new int[n];
        int j = n-2;
        int i = 1;
        while(i < n){
            leftSum[i] = leftSum[i-1] + nums[i-1];
            i++;
            rightSum[j] = rightSum[j+1] + nums[j+1];
            j--;
        }
        int k = 0;
        int[] answer = new int[n];
        while(k < n){
            answer[k] = Math.abs(leftSum[k] - rightSum[k]);
            k++;
        }

        return answer;
    }
}