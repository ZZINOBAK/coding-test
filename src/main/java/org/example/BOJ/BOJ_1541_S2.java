package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//잃어버린 괄호
//수학, Greedy, String, Parsing
class BOJ_1541_S2 {
    static int[] memo;
    static int c;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] a = br.readLine().split("-");
        memo = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            String[] b = a[i].split("[+]");
            c = 0;
            for (int j = 0; j < b.length; j++) {
                c += Integer.parseInt(b[j]);
            }
            memo[i] = c;
        }

        int r =memo[0];
        for (int i = 1; i < memo.length; i++) {
            r -= memo[i];
        }
        System.out.println(r);

        // 55-50+40 -> -35
        // 10+20+30+40 -> 100
        // 00009-00009 -> 0

    }
}
