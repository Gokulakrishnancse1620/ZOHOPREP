class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        // Your code goes here
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int n=intervals.length;
        for(int i=1;i<n;i++){
            if(intervals[i][0]<intervals[i-1][1]){
                return false;
            }
        }
        return true;
    }
}
