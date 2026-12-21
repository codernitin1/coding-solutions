class Solution {
    int count = 0;
    String ans = "";

    public String getPermutation(int n, int k) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }

        Set<Integer> set = new HashSet<>();
        List<Integer> temp = new ArrayList<>();
        solve(nums, k, set, temp);
        return ans;
    }

    private void solve(int[] arr, int k, Set<Integer> set, List<Integer> temp) {
        if (!ans.isEmpty()) return;

        if (temp.size() == arr.length) {
            count++;
            if (count == k) {
                StringBuilder sb = new StringBuilder();
                for (int num : temp) sb.append(num);
                ans = sb.toString();
            }
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!set.contains(arr[i])) {
                temp.add(arr[i]);
                set.add(arr[i]);
                solve(arr, k, set, temp);
                set.remove(arr[i]);
                temp.remove(temp.size() - 1);
            }
        }
    }
}