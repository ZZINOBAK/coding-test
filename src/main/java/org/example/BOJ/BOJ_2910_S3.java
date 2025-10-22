package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BOJ_2910_S3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] a = br.readLine().split(" ");
        int[] b = new int[Integer.parseInt(a[0])+1];

        String[] c = br.readLine().split(" ");
        for (int i = 1; i < b.length; i++) {
            b[i] = Integer.parseInt(c[i-1]);
        }

        int[] d = new int[Integer.parseInt(a[1]) + 1];

        for (int i = 1; i < b.length; i++) {
            if (d[b[i]] == 0) {
                d[b[i]] = i;
            }
        }

        Map<Integer, Integer> e = new HashMap<>();
        for (int i = 1; i < d.length; i++) {
            e.put(i, 0);
        }
        for (int i = 1; i < b.length; i++) {
            int f = e.get(b[i]);
            e.replace(b[i], f+1);
        }


        List<Integer> bb = new ArrayList<>();
        while(!e.isEmpty()) {
            int max = 0;
            int key = 0;
            for (Map.Entry<Integer, Integer> i : e.entrySet()) {
                if (max < i.getValue()) {
                    max = i.getValue();
                    key = i.getKey();
                } else if (max == i.getValue()) {
                    max = (d[i.getKey()] > d[key]) ? max : i.getValue();
                    key = (d[i.getKey()] > d[key]) ? key : i.getKey();
                }
            }
            e.remove(key);
            for (int i = 0; i < b.length; i++) {
                if (b[i] == key) {
                    bb.add(b[i]);
                }
            }
        }
        for (int i = 0; i < b.length - 1; i++) {
            System.out.print(bb.get(i) + " ");
        }


    }
}
