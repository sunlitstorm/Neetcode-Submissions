class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> output = new ArrayList<>();
        boolean[] visited = new boolean[strs.length];

        for (int i = 0; i < strs.length; i++) {

            if (visited[i]) {
                continue;
            }

            List<String> temp = new ArrayList<>();
            temp.add(strs[i]);
            visited[i] = true;

            char[] first = strs[i].toCharArray();
            Arrays.sort(first);

            for (int j = i + 1; j < strs.length; j++) {

                if (!visited[j] && strs[i].length() == strs[j].length()) {

                    char[] second = strs[j].toCharArray();
                    Arrays.sort(second);

                    if (Arrays.equals(first, second)) {
                        temp.add(strs[j]);
                        visited[j] = true;
                    }
                }
            }

            output.add(temp);
        }

        return output;
    }
}