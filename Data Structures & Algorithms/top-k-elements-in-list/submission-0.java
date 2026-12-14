class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> frequency = new HashMap<>();

        // Count frequencies
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Get unique numbers
        ArrayList<Integer> freqOrder = new ArrayList<>(frequency.keySet());

        // Sort by frequency, highest first
        freqOrder.sort((a, b) -> frequency.get(b) - frequency.get(a));

        // Get top k
        int[] output = new int[k];

        for (int i = 0; i < k; i++) {
            output[i] = freqOrder.get(i);
        }

        return output;
    }
}