class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        if(stones.length==1){
            return stones[0];
        }
        for(int i:stones){
            pq.add(i);
        }
        while(pq.size()>1){
            int x=pq.poll();
            int y=pq.poll();
            pq.add(x-y);
        }
        return pq.peek();
    }
}
