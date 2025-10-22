package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import static java.lang.Math.min;
//설탕 배달
//수학, DP, Greedy
class BOJ_2839_S4 {
    // n%5
    // 1 -> 1+5 -> 6 -> pass
    // 2 -> 2+5 -> 7 -> 7+5 -> 12 -> pass
    // 3 -> pass
    // 4 -> 4+5 -> 9 -> pass
    // -1 : 1, 2, 4
    static Integer[] memo;
    static final int INF = 1_000_000_000; // 불가능을 표현할 큰 수

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        memo = new Integer[N + 1];


//        System.out.println(sugar(N));
//        System.out.println(sugarDp(N));

        int c = sugarDp(N);
        if (c == INF) {
            System.out.println(-1);
        } else {
            System.out.println(c);
        }
    }

    static int sugar(int N) {
        if (N == 4 || N == 7) {
            return -1;
        }
        int a = N % 5;

        if (a == 1) {
            return (N / 5) + 1;
        } else if (a == 2) {
            return (N / 5) + 2;
        } else if (a == 3) {
            return (N / 5) + 1;
        } else if (a == 4) {
            return (N / 5) + 2;
        } else {
            return N / 5;
        }
    }

    static int sugarDp(int N) {

        if (N == 0) return 0;
        if (N < 0) return INF;
        if (memo[N] != null) return memo[N];

        int a = sugarDp(N-5);
        int b = sugarDp(N-3);
        int best = min(a, b);
        return memo[N] = (best >= INF ? INF : best + 1);

    }
}
