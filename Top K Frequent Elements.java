//using min heap

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
           Map<Integer, Integer> freq = new HashMap<>();
    for (int num : nums)
        freq.put(num, freq.getOrDefault(num, 0) + 1);

    // Min-heap ordered by frequency
    PriorityQueue<Integer> minHeap =
        new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));

    for (int key : freq.keySet()) {
        minHeap.offer(key);
        if (minHeap.size() > k)
            minHeap.poll(); // evict least frequent
    }

    int[] result = new int[k];
    for (int i = k - 1; i >= 0; i--)
        result[i] = minHeap.poll();
    return result;
}
}

//bucket array

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Index = frequency, value = list of numbers with that frequency
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int count = entry.getValue();
            if (buckets[count] == null) {
                buckets[count] = new ArrayList<>();
            }
            buckets[count].add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int count = buckets.length - 1; count >= 0 && idx < k; count--) {
            if (buckets[count] != null) {
                for (int num : buckets[count]) {
                    result[idx++] = num;
                    if (idx == k) {
                        break;
                    }
                }
            }
        }

        return result;
    }
}
