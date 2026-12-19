class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) {
            return ans;
        }

        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for (int i = 0; i < m; i++) {
            arr1[p.charAt(i) - 'a']++;
            arr2[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(arr1, arr2)) {
            ans.add(0);
        }

        for (int i = m; i < n; i++) {

            arr2[s.charAt(i) - 'a']++;

            arr2[s.charAt(i - m) - 'a']--;

            if (Arrays.equals(arr1, arr2)) {
                ans.add(i - m + 1);
            }
        }

        return ans;
    }
}