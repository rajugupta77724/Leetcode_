class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                d[Math.max(0, i-lights[i])]++;
                d[Math.min(n, i+lights[i]+1)]--;
            }
        }
        int ans = 0, curr = 0;
        for (int i = 0; i < n; i++) {
            curr += d[i];
            if (curr == 0) {
                ans++;
                curr++;
                d[Math.min(n, i+3)]--;
            }
        }
        return ans;
    }
}