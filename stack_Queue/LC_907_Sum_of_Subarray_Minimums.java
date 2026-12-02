import java.util.Stack;

public class LC_907_Sum_of_Subarray_Minimums {
    class Solution {
        public int[] findprevsmallest(int[] arr) {
            int n = arr.length;
            int[] prev = new int[arr.length];
            // finding prev smallest ele index and storing in stack along with its ele -
            // if we could only store - ind - in stack - that will also work - only cond in while loop changes
            Stack<int[]> st = new Stack<>();
            for (int i = 0; i < n; i++) {
                // find smallest ele - index
                while (!st.isEmpty() && st.peek()[0] >= arr[i]) {
                    st.pop();
                }
                prev[i] = st.isEmpty() ? -1 : st.peek()[1];

                st.push(new int[] { arr[i], i });
            }
            return prev;
        }

        public int[] findnextsmallest(int[] arr) {
            int n = arr.length;
            int[] next = new int[arr.length];
            // find next smallest ele
            Stack<int[]> st = new Stack<>();
            for (int i = n - 1; i >= 0; i--) {
                // remove until we did not get smallest ele than curr -
                while (!st.isEmpty() && st.peek()[0] > arr[i]) {
                    st.pop();
                }
                //
                next[i] = st.isEmpty() ? n: st.peek()[1];
                st.push(new int[] { arr[i], i });
            }
            return next;
        }

        public int sumSubarrayMins(int[] arr) {
            int n = arr.length;
            // goal is to find - in how many sub-arrays curr ele will be minimun -
            int[] prev = findprevsmallest(arr);
            int[] next = findnextsmallest(arr);
            long res = 0;
            int mod = 1000000007;
            for (int i = 0; i < n; i++) {
                // finding length -
                // i-left where left always be smaller - prev smallest ele
                long l = i-prev[i];
                // if no prev smallest - then len will be i+1 -- ( and we are storinng prev[i] as -1 -- when stack is empty - -- (i-(-1))) -- i+1
                // also same for next - n -i --

                // i - right -- right is next smallest ele -
                //
                long r = next[i]-i;

                long contri = l*r*arr[i];
                res = ( res + contri )%mod;
            }
            return (int)res;

        }
    }
}
