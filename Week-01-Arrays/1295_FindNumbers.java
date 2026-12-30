// LeetCode 1295: Find Numbers with Even Number of Digits
// Time Complexity: O(N * D) or O(N) | Space Complexity: O(1)

class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i=0; i<nums.length; i++){
            int n = nums[i];
            int digits = 0;
            int temp = n;
            while(temp>0){
                temp = temp/10;
                digits++;
            }
            if (digits % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
