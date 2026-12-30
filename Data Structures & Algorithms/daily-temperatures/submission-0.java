class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int [] result = new int[n];

        for(int j = 0; j < n ; j++){
            for(int k = j+1; k< n; k++){
                if(temperatures[k] > temperatures[j]){
                  result[j] = k - j;
                  break;   
                }
            }

        }
    return result; }
}
