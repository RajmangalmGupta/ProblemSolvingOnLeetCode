class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        Stack<Integer> stack = new Stack<>();
        int[] ans = new int[n];
        int prevTime = 0;
        for(String log:logs){
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            String type = parts[1];
            int timestamp = Integer.parseInt(parts[2]);
            if(type.equals("start")){
                if(!stack.isEmpty()){
                    ans[stack.peek()] += timestamp-prevTime;
                }
                stack.push(id);
                prevTime = timestamp;
            }else{
                ans[stack.pop()] += timestamp-prevTime+1;
                prevTime = timestamp+1;
            }
        }
        return ans;
    }
}