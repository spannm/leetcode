package io.github.spannm.leetcode.lc2.lc2800;

import io.github.spannm.leetcode.LeetcodeProblem;

import java.util.Arrays;

/**
 * 2842. Count K-Subsequences of a String With Maximum Beauty.
 */
class Problem2842 extends LeetcodeProblem {

    private static final int MOD = (int) 1e9 + 7;

    int countKSubsequencesWithMaxBeauty(String s, int k) {
        int[] f = new int[26];
        int n = s.length();
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (++f[s.charAt(i) - 'a'] == 1) {
                cnt++;
            }
        }
        if (cnt < k) {
            return 0;
        }
        Integer[] vs = new Integer[cnt];
        for (int i = 0, j = 0; i < 26; i++) {
            if (f[i] > 0) {
                vs[j++] = f[i];
            }
        }
        Arrays.sort(vs, (a, b) -> b - a);
        long ans = 1;
        int val = vs[k - 1];
        int x = 0;
        for (int v : vs) {
            if (v == val) {
                x++;
            }
        }
        for (int v : vs) {
            if (v == val) {
                break;
            }
            k--;
            ans = ans * v % MOD;
        }
        int[][] c = new int[x + 1][x + 1];
        for (int i = 0; i <= x; i++) {
            c[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                c[i][j] = (c[i - 1][j - 1] + c[i - 1][j]) % MOD;
            }
        }
        ans = ans * c[x][k] % MOD * qpow(val, k) % MOD;
        return (int) ans;
    }

    private long qpow(long a, int n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % MOD;
            }
            a = a * a % MOD;
        }
        return ans;
    }

}
