class Solution {
    public int minDeletion(String s, int k) {
        int freq [] = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);
        int alag = 0;
        for (int f : freq) {
            if (f > 0) {
                alag++;
            }
        }
        int del = 0;
        int remove = alag - k;
        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                del += freq[i];
                remove--;
            }
        }
        return del;
    }
}