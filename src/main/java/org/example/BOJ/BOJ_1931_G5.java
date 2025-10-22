package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

// 회의실 배정
// Greedy, Sort
class BOJ_1931_G5 {
    static int[][] a;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        a = new int[N][];

        for (int i = 0; i < N; i++) {
            String[] b = br.readLine().split(" ");
            for (int j = 0; j < b.length; j++) {
                a[i][j] = Integer.parseInt(b[j]);
            }
        }
        Arrays.sort(a);

        for (int i = 0; i < a.length; i++) {
        }

    }

//            11
//            1 4
//            3 5
//            0 6
//            5 7
//            3 8
//            5 9
//            6 10
//            8 11
//            8 12
//            2 13
//            12 14
//    -> 4
}
