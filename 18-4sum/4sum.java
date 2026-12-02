class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> S = new HashSet<>();
        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i+1 ; j< nums.length ; j++){
                Set<Long> set = new HashSet<>();
                for(int k = j+1 ; k < nums.length ; k++){
                    long sum = (long)nums[i] + nums[j] + nums[k];
                    long l = (long)target - sum;
                    if(set.contains(l)){
                        List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k],(int)l);
                        Collections.sort(temp); 
                        S.add(temp);
                    }
                    set.add((long)nums[k]);
                }
            }
        }
        return new ArrayList<>(S);
    }
}