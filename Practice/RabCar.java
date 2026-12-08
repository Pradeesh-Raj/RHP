package BFS;

import java.util.*;

public class RabCar {
    public static int[][] diff = {
        {-1,-1}, {-1,0}, {-1, 1},
        {0,-1}, {0,1},
        {1, -1}, {1, 0}, {1,1}
    };

    public static int bfs(char[][] grid, Queue<int[]> q, boolean[][] vis, int R, int C) {
        int level = -1;
        while(!q.isEmpty()) {
            level++;
            int size = q.size();
            while(size-- > 0) {
                int[] cell = q.poll();
                int row = cell[0], col = cell[1];
                if(grid[row][col] == 'C') return level;
                for(int i = 0 ; i < 8 ; i++) {
                    int ar = row + diff[i][0];
                    int ac = col + diff[i][1];
                    if(ar >= 0 && ar < R && ac >= 0 && ac < C && !vis[ar][ac] && grid[ar][ac] != '1') {
                        q.offer(new int[]{ar, ac});
                        vis[ar][ac] = true;
                    }
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        sc.nextLine();
        char[][] grid = new char[R][C];
        boolean[][] vis = new boolean[R][C];
        Queue<int[]> q = new LinkedList<>();
        
        for(int i = 0 ; i < R ; i++) {
            for(int j = 0 ; j < C ; j++) {
                grid[i][j] = sc.next().charAt(0);
                if(grid[i][j] == 'R') {
                    q.offer(new int[] {i, j});
                    vis[i][j] = true;
                }
            }
        }
        
        System.out.println(bfs(grid, q, vis, R, C));

        sc.close();
    }
}
