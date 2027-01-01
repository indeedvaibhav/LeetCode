class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int count = 0;

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int j=0;j<nums.length;j++){
            if(map.containsKey(nums[j]-diff) && map.containsKey(nums[j]+diff))
                count++;
        }
       return count;
    }
}
