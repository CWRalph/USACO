package bronze;

import java.util.*;
import java.io.*;

public class PrefixSum {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens())
            st = new StringTokenizer(br.readLine());
        return st.nextToken();
    }
    static int nextInt() throws IOException { return Integer.parseInt(next()); }
    static long nextLong() throws IOException { return Long.parseLong(next()); }
    static double nextDouble() throws IOException { return Double.parseDouble(next()); }

    public static int[] getPsum(int[] arr) {
        int[] psums = new int[arr.length + 1];
        if(arr.length == 0) return psums;

        psums[0] = 0;
        for(int i = 0; i < arr.length; i++){
            psums[i+1] = psums[i] + arr[i];
        }
        return psums;
    }

    public static void main(String[] args) throws IOException {
        int t = nextInt(); //# test cases

        for(int i = 0; i < t; i++) {

            int n = nextInt();
            int total = 0;
            int[] a = new int[n];
            char[] input = next().toCharArray();

            for(int j = 0; j < n; j++) {
                a[j] = input[j] - '0';
            }

            int[] psum = getPsum(a);

            for (int j = 0; j < a.length; j++) {
                for (int k = j + 1; k < a.length + 1; k++) {
                    if (psum[k] - psum[j] == k-j) total++;
                }
            }

            out.println(total);
        }

        // always flush at the end
        out.flush();
    }
}