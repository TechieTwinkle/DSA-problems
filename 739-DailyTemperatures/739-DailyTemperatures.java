// Last updated: 09/12/2026, 17:24:59
class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        Stack<Integer> st = new Stack<>();
        int []ans = new int[n];
        for(int i = 0; i<n; i++){
            while(!st.isEmpty() && temp[i]>temp[st.peek()]){
                int prev = st.pop();
                ans[prev] = i-prev;
            }
            st.push(i);
        }
        return ans;





        //int n = temp.length;
        //List<Integer> li = new ArrayList<>();
        //for(int i = 0; i<n; i++){
        //    int days = 0;
        //    for(int j = i+1; j<n ; j++){
        //        if(temp[j] > temp[i]){
        //            days = j-i;
        //            break;
        //        }
        //        //if(j == n) li.add(0);
        //    }
        //    li.add(days);
        //}
        //int[] ans = new int[li.size()];
        //for(int i = 0; i<li.size(); i++){
        //    ans[i] = li.get(i);
        //}
        //return ans;
    }
}