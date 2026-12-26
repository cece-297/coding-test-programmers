class Solution {
    public int[] solution(int n) {
        int count = 0;
        for(int i = 1; i <= n; i++) {
            if(n%i == 0) {
                count++;
            }
        }
        int index = 0;
        int[] a = new int[count];
        for(int i = 1; i <= n; i++) {
            if(n%i == 0) {
                a[index] = i;
                index++;
            }
        }
        return a;
    }
}