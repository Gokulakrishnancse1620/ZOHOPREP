class Solution {
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) {
        //your code goes here
        List<int[]> result=new ArrayList<>();
        int n=Intervals.length;
        int i=0;
        while(i<n&&Intervals[i][1]<newInterval[0]){
            result.add(Intervals[i]);
            i++;
        }
        while(i<n&&Intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(newInterval[0],Intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],Intervals[i][1]);
            i++;

        }
        result.add(newInterval);
        while(i<n){
            result.add(Intervals[i]);
            i++;
        }
        return result.toArray(new int[result.size()][]);
    }
}
