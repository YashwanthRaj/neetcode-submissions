class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int index = 0;
        List<int[]> solutionList = new ArrayList<>();

        while(index < intervals.length && newInterval[0] > intervals[index][1]){
            solutionList.add(intervals[index]);
            index++;
        }

        while(index < intervals.length && intervals[index][0] <= newInterval[1]){
            newInterval[0] = Math.min(newInterval[0], intervals[index][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[index][1]);
            index++;
        }
        solutionList.add(newInterval);

        while(index < intervals.length){
            solutionList.add(intervals[index]);
            index++;
        }

        return solutionList.toArray(new int[solutionList.size()][]);
        
    }
}
