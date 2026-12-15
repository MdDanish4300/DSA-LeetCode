import java.util.*;

class Solution {

    public int[][] merge(int[][] intervals) {

        // Step 1: Create a list to store merged intervals
        List<int[]> result = new ArrayList<>();

        int n = intervals.length;

        // Step 2: Sort intervals by starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 3: Initialize the first interval
        int start = intervals[0][0];
        int end = intervals[0][1];

        // Step 4: Traverse the remaining intervals
        for (int i = 1; i < n; i++) {

            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            // Step 5: Check whether intervals overlap
            if (end >= nextStart) {

                // Merge overlapping intervals
                end = Math.max(end, nextEnd);

                continue;
            }

            // Step 6: Store the previous interval
            result.add(new int[]{start, end});

            // Start processing the next interval
            start = nextStart;
            end = nextEnd;
        }

        // Step 7: Add the last remaining interval
        result.add(new int[]{start, end});

        // Step 8: Convert ArrayList into a 2D array
        return result.toArray(new int[result.size()][]);
    }
}