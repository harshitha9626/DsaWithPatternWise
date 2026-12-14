class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
        Arrays.sort(nums);
        return nums[nums.length-k];
        
        
        
           }
}