import java.util.*;

class Solution {

    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals by starting point
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> res = new ArrayList<>();

        // Step 2: Initialize first interval
        int start = intervals[0][0];
        int end = intervals[0][1];

        // Step 3: Traverse intervals
        for (int i = 1; i < intervals.length; i++) {

            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            // Check overlap
            if (end >= nextStart) {

                end = Math.max(end, nextEnd);

            } else {

                // Store previous interval
                res.add(new int[]{start, end});

                // Update current interval
                start = nextStart;
                end = nextEnd;
            }
        }

        // Step 4: Add last interval
        res.add(new int[]{start, end});

        return res.toArray(new int[res.size()][]);
    }
}