package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//바이러스
//그래프 이론, 그래프 탐색, BFS, DFS
class BOJ_2606_S3 {
    static boolean[] visit;
    static int[][] edge;
    static int count;


    static void dfs(int N) {
        if (visit[N]) {
            return;
        }
        count++;
        visit[N] = true;

        for (int i = 1; i < edge.length; i++) {
            if (!visit[i] && edge[N][i] == 1) {
                dfs(i);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int c = Integer.parseInt(br.readLine());
        visit = new boolean[c + 1];
        edge = new int[c + 1][c + 1];

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            String[] input = br.readLine().split(" ");
            edge[Integer.parseInt(input[0])][Integer.parseInt(input[1])] = 1;
            edge[Integer.parseInt(input[1])][Integer.parseInt(input[0])] = 1;
        }
        count = 0;

        dfs(1);

        System.out.println(count - 1);
    }
}
