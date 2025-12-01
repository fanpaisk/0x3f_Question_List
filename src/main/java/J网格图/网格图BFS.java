package J网格图;

import H队列.设计;

import java.util.*;
// TODO 用队列，直到队列为空意味bfs结束，while进行连续的出队和它周边的未标记的点入队
//  如果需要记录层数可以:
//  1.二维数组：记录每个点的层数 (推荐)
//  2.int引用：一次性遍历把当前层数作为目标，每遍历一次层数加1

// TODO 需要注意的是，在入队时标记并记录层数，使处理别的点时不混乱
public class 网格图BFS {
    /// 2演示 int step记录层数
    public int nearestExit(char[][] maze, int[] entrance) {
        int[][] dir = new int[][]{{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(entrance);
        visited[entrance[0]][entrance[1]] = true;
        int step = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            step++;
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                int x = cur[0];
                int y = cur[1];
                for (int[] des : dir) {
                    int nx = x + des[0];
                    int ny = y + des[1];
                    if (nx >= 0 && nx <= maze.length - 1 && ny >= 0 && ny <= maze[0].length - 1 && maze[nx][ny] == '.' && !visited[nx][ny]) {
                        if (nx == 0 || ny == 0 || nx == maze.length - 1 || ny == maze[0].length - 1) {
                            return step;
                        }
                        visited[nx][ny] = true;
                        queue.offer(new int[]{nx, ny});
                    }
                }
            }
        }
        return -1;
    }
    /// 1演示 int[][] step记录层数
    public int shortestPathBinaryMatrix(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return -1;
        }
        if (grid[0][0]==1||grid[grid.length-1][grid.length-1]==1){
            return -1;
        }
        int[][]dir=new int[][]{{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
        boolean[][] visited= new boolean[grid.length][grid.length];
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{0,0});
        int[][] step = new int[grid.length][grid.length];
        visited[0][0]=true;
        step[0][0]=1;
        while (!queue.isEmpty()){
                int[] remove = queue.remove();
                int x = remove[0];
                int y = remove[1];
            //注意这里无需int size，for (int i = 0; i < size; i++)
                if (x== grid.length-1&&y== grid.length-1){
                    return step[x][y];
                }
                for (int j = 0; j <8 ; j++) {
                    int nx=x+dir[j][0];
                    int ny=y+dir[j][1];
                    if (nx>=0&&nx<= grid.length-1&&ny>=0
                            &&ny<= grid.length-1&&!visited[nx][ny]&&grid[nx][ny]==0){
                        visited[nx][ny]=true;
                        step[nx][ny]=step[x][y]+1;
                        queue.add(new int[]{nx,ny});
                    }
                }
        }
        return -1;
    }
    public int maxDistance(int[][] grid) {
        int[][] dir = new int[][]{{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        Queue<int[]> queue = new LinkedList<>();
        List<int[]> land = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    queue.offer(new int[]{i, j});
                    land.add(new int[]{i, j});
                }
            }
        }
        if (land.isEmpty() || land.size() == grid.length * grid[0].length) {
            return -1;
        }
        int step = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            step++;
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                int x = cur[0];
                int y = cur[1];
                for (int[] des : dir) {
                    int nx = x + des[0];
                    int ny = y + des[1];
                    if (nx >= 0 && nx <= grid.length - 1 && ny >= 0 && ny <= grid[0].length - 1 && grid[nx][ny] == 0) {
                        grid[nx][ny] = step;
                        queue.offer(new int[]{nx, ny});
                    }
                }
            }
        }
        int max = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == step - 1) {
                    int len=Integer.MAX_VALUE;
                    for (int k = 0; k < land.size(); k++) {
                        len = Math.min(len, Math.abs(i - land.get(k)[0]) + Math.abs(j - land.get(k)[1]));

                    }
                    max=Math.max(max,len);
                }
            }
        }
        return max;
    }
    public int orangesRotting(int[][] grid) {
        int[][] dir = new int[][]{{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        Queue<int[]> queue = new LinkedList<>();
        boolean have=false;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    visited[i][j] = true;
                }else if(grid[i][j]==2){
                    visited[i][j]=true;
                    queue.offer(new int[]{i,j});
                }else if(grid[i][j]==1){
                    have=true;
                }
            }
        }
        if (!have){
            return 0;
        }
        int step = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            step++;
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                int x = cur[0];
                int y = cur[1];
                for (int[] des : dir) {
                    int nx = x + des[0];
                    int ny = y + des[1];
                    if (nx>=0&&nx<grid.length&&ny>=0&&ny<grid[0].length &&!visited[nx][ny]){
                        visited[nx][ny]=true;
                        queue.offer(new int[]{nx, ny});
                    }
                }
            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (!visited[i][j]) {
                    return -1;
                }
            }
        }
        return step-1;
    }
}
//1926. 迷宫中离入口最近的出口
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个 m x n 的迷宫矩阵 maze （下标从 0 开始），矩阵中有空格子（用 '.' 表示）和墙（用 '+' 表示）。同时给你迷宫的入口 entrance ，用 entrance = [entrancerow, entrancecol] 表示你一开始所在格子的行和列。
//
//每一步操作，你可以往 上，下，左 或者 右 移动一个格子。你不能进入墙所在的格子，你也不能离开迷宫。你的目标是找到离 entrance 最近 的出口。出口 的含义是 maze 边界 上的 空格子。entrance 格子 不算 出口。
//
//请你返回从 entrance 到最近出口的最短路径的 步数 ，如果不存在这样的路径，请你返回 -1 。1162. 地图分析
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//你现在手里有一份大小为 n x n 的 网格 grid，上面的每个 单元格 都用 0 和 1 标记好了。其中 0 代表海洋，1 代表陆地。
//
//请你找出一个海洋单元格，这个海洋单元格到离它最近的陆地单元格的距离是最大的，并返回该距离。如果网格上只有陆地或者海洋，请返回 -1。
//
//我们这里说的距离是「曼哈顿距离」（ Manhattan Distance）：(x0, y0) 和 (x1, y1) 这两个单元格之间的距离是 |x0 - x1| + |y0 - y1| 。1091. 二进制矩阵中的最短路径
//已解答
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个 n x n 的二进制矩阵 grid 中，返回矩阵中最短 畅通路径 的长度。如果不存在这样的路径，返回 -1 。
//
//二进制矩阵中的 畅通路径 是一条从 左上角 单元格（即，(0, 0)）到 右下角 单元格（即，(n - 1, n - 1)）的路径，该路径同时满足下述要求：
//
//路径途经的所有单元格的值都是 0 。
//路径中所有相邻的单元格应当在 8 个方向之一 上连通（即，相邻两单元之间彼此不同且共享一条边或者一个角）。
//畅通路径的长度 是该路径途经的单元格总数。1162. 地图分析
//已解答
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//你现在手里有一份大小为 n x n 的 网格 grid，上面的每个 单元格 都用 0 和 1 标记好了。其中 0 代表海洋，1 代表陆地。
//
//请你找出一个海洋单元格，这个海洋单元格到离它最近的陆地单元格的距离是最大的，并返回该距离。如果网格上只有陆地或者海洋，请返回 -1。
//
//我们这里说的距离是「曼哈顿距离」（ Manhattan Distance）：(x0, y0) 和 (x1, y1) 这两个单元格之间的距离是 |x0 - x1| + |y0 - y1| 。542. 01 矩阵
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个由 0 和 1 组成的矩阵 mat ，请输出一个大小相同的矩阵，其中每一个格子是 mat 中对应位置元素到最近的 0 的距离。
//
//两个相邻元素间的距离为 1 。994. 腐烂的橘子
//中等
//相关标签
//premium lock icon
//相关企业
//在给定的 m x n 网格 grid 中，每个单元格可以有以下三个值之一：
//
//值 0 代表空单元格；
//值 1 代表新鲜橘子；
//值 2 代表腐烂的橘子。
//每分钟，腐烂的橘子 周围 4 个方向上相邻 的新鲜橘子都会腐烂。
//
//返回 直到单元格中没有新鲜橘子为止所必须经过的最小分钟数。如果不可能，返回 -1 。