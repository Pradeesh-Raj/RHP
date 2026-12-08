package SegementTree;

import java.util.*;

public class StaticRangeMinQueries {

    public static int find(int[] seg, int node, int nl, int nr, int ql, int qr) {
        if(nr < ql || nl > qr) return Integer.MAX_VALUE;
        if(nl >= ql && nr <= qr) return seg[node];
        int mid = (nl+nr) / 2;
        int lMin = find(seg, 2*node, nl, mid, ql, qr);
        int rMin = find(seg, 2*node+1, mid+1, nr, ql, qr);

        return Math.min(lMin, rMin);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Q = sc.nextInt();
        int newN = 1;
        while(newN < N) {
            newN = newN*2;
        }
        int[] seg = new int[newN+newN];
        Arrays.fill(seg, Integer.MAX_VALUE);

        for(int i = newN ; i < newN+N ; i++) {
            seg[i] = sc.nextInt();
        }

        for(int i = newN-1 ; i > 0 ; i--) {
            seg[i] = Math.min(seg[i+i], seg[2*i+1]);
        }
        N = newN;
        while(Q-- > 0) {
            int ql = sc.nextInt();
            int qr = sc.nextInt();
            System.out.println(find(seg, 1, 1, N, ql, qr));
        }
        sc.close();
    }
}