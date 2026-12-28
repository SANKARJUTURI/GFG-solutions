
class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        long sumMin = 0, sumMax = 0;

        // Sum of all subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] >= arr[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                sumMin += (long) arr[mid] *
                          (mid - left) * (i - mid);
            }
            st.push(i);
        }

        st.clear();

        // Sum of all subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] <= arr[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                sumMax += (long) arr[mid] *
                          (mid - left) * (i - mid);
            }
            st.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}