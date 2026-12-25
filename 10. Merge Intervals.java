class Solution {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        // Your code goes here
        int n=intervals.size();
        intervals.sort((a,b)->Integer.compare(a.get(0),b.get(0)));
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            int start=intervals.get(i).get(0);
            int end=intervals.get(i).get(1);
             if (!ans.isEmpty() && end <= ans.get(ans.size() - 1).get(1)) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {

                if (intervals.get(j).get(0) <= end) {
                    end = Math.max(end, intervals.get(j).get(1));
                } else {
                    break;
                }
            }

            ans.add(Arrays.asList(start, end));
        }

        return ans;
    }
}



class Solution {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        // Your code goes here
        int n=intervals.size();
        intervals.sort((a,b)->Integer.compare(a.get(0),b.get(0)));
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(ans.isEmpty()||intervals.get(i).get(0)>ans.get(ans.size()-1).get(1)){
                ans.add(new ArrayList<>(intervals.get(i)));
            }
            else{
                ans.get(ans.size()-1).set(1,Math.max(ans.get(ans.size()-1).get(1),intervals.get(i).get(1)));
            }
        }
        return ans;
    }
}
