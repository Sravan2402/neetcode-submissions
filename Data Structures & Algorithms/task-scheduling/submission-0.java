
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> pq =
            new PriorityQueue<>((a, b) -> b - a);

        for (int f : freq) {
            if (f > 0) {
                pq.offer(f);
            }
        }

        int res = 0;

        while (!pq.isEmpty()) {

            List<Integer> li = new ArrayList<>();

            int cycle = n + 1;

            for (int i = 0; i < cycle; i++) {

                if (!pq.isEmpty()) {
                    int curr = pq.poll();

                    curr--;

                    if (curr > 0) {
                        li.add(curr);
                    }
                }

                res++;

                if (pq.isEmpty() && li.isEmpty()) {
                    break;
                }
            }

            for (int f : li) {
                pq.offer(f);
            }
        }

        return res;
    }
}
