class Solution {
public:
    int minDeletion(string s, int k) {
        unordered_map<char, int> freq;

        for (char ch : s) {
            freq[ch]++;
        }

        vector<int> counts;

        for (auto it : freq) {
            counts.push_back(it.second);
        }

        if (counts.size() <= k) {
            return 0;
        }

        sort(counts.begin(), counts.end());

        int ans = 0;
        int removeCount = counts.size() - k;

        for (int i = 0; i < removeCount; i++) {
            ans += counts[i];
        }

        return ans;
    }
};