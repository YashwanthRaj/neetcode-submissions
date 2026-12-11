/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {

        List<Interval> sortedIntervals = new ArrayList<>();
        
        while(intervals.size() > 0){
            int currentLowestStart = intervals.get(0).start;
            int currentLowerstIndex = 0;

            for(int i = 1; i < intervals.size(); i++){
                if(intervals.get(i).start < currentLowestStart){
                    currentLowestStart = intervals.get(i).start;
                    currentLowerstIndex = i;
                }
            }

            sortedIntervals.add(intervals.get(currentLowerstIndex));
            intervals.remove(currentLowerstIndex);


        }

        for(int i = 0; i < sortedIntervals.size()-1; i++){
            Interval currentInterval = sortedIntervals.get(i);
            Interval nextInterval = sortedIntervals.get(i+1);

            if(currentInterval.end > nextInterval.start){
                return false;
            }
            
        }

        return true;

    }
}
