package org.example.BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

class BOJ_9012_S4 {
    static String[][] str;
    static int c;
    static Stack<String> a;

    static void first(int T) {
        for (int i = 0; i < T; i++) {
            c = 0;
            for (String a : str[i]) {
                if (a.equals("(")) {
                    c++;
                } else {
                    c--;
                }
                if(c < 0) {
                    break;
                }
            }
            if (c == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

    static void stack(int T) {
        for (int i = 0; i < T; i++) {
            a = new Stack<>();
            for (String b : str[i]) {
                if(b.equals("(")) {
                    a.push(b);
                } else {
                    if (a.isEmpty()) {
                        a = null;
                        break;
                    }
                    a.pop();
                }
            }
            if (a == null || !a.isEmpty()) {
                System.out.println("NO");
            } else {
                System.out.println("YES");

            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        str = new String[T][];

        for (int i = 0; i < T; i++) {

            str[i] = br.readLine().split("");
        }

//        first(T);

        stack(T);


    }

}
