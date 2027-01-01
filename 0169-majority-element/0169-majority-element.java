class Solution {
    public int majorityElement(int[] nums) {

        // Stores the current majority candidate
        int candidate = 0;

        // Tracks the voting balance of the candidate
        int count = 0;

        // Traverse the array
        for (int i = 0; i < nums.length; i++) {

            // If count becomes 0, select the current element
            // as the new candidate
            if (count == 0) {
                candidate = nums[i];
            }

            // If the current element matches the candidate,
            // increase its voting count
            if (nums[i] == candidate) {
                count++;
            }

            // If the current element is different,
            // decrease the voting count (cancel one vote)
            else {
                count--;
            }
        }

        // Return the final candidate
        // Assumes a majority element is guaranteed to exist
        return candidate;
    }
}