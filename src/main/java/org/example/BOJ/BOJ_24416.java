package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class BOJ_24416 {
    static Integer[] memo;
    static int chr;
    static int chd;

    public static void main(String[] args) throws IOException {
        chr = 1;
        chd = 0;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        memo = new Integer[n+1];

        //0 1 1 2 3 5 8 13 21 ...
        //0은 0번째 피보나치 수를 의미
        rc(n);
        dp(n);

        System.out.println(chr + " " + chd);


    }

    static int rc(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            chr++;
            return rc(n-1) + rc(n-2);
        }
    }

    static int dp(int n) {


        int a = 3;
        memo[0] = 0;
        memo[1] = 1;
        memo[2] = 1;

        if(n == 1 || n == 2) {
            return memo[n];
        }
        while(a <= n) {
            chd++;
            if(memo[a] != null) {
                a++;
            } else if(memo[a] == null) {
                memo[a] = memo[a-1] + memo[a-2];
                a++;
            }
        }
        return memo[a-1];
    }

}
