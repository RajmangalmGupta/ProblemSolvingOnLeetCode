class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Map<Integer,Integer> mp = new HashMap<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=1;i<=n;i++){
            mp.put(i,0);
        }
        for(int a:nums){
            mp.put(a, mp.get(a)-1);
        }
        List<Integer> lt = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            if(entry.getValue()==0){
                lt.add(entry.getKey());
            }
        }
        return lt;
    }
}