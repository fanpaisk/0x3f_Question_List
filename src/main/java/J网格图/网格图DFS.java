package J网格图;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// TODO 写一个dfs方法递归
public class 网格图DFS {
    public int numIslands(char[][] grid) {
        int count=0;
        for (int i = 0; i <grid.length ; i++) {
            for (int j = 0; j <grid[i].length ; j++) {
                if (grid[i][j]=='1'){
                    dfs(i,j,grid);
                    count++;
                }
            }
        }
        return count;
    }
    public  void dfs(int i,int j,char[][]grid){
        if ( i<0||j<0||i > grid.length - 1||j>grid[i].length-1||grid[i][j] == '0' ){
            return;
        }
        grid[i][j]='0';
        dfs(i-1,j,grid);
        dfs(i,j+1,grid);
        dfs(i+1,j,grid);
        dfs(i,j-1,grid);
    }
    int max=0;
    int cur=0;
    public int maxAreaOfIsland(int[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                cur=0;
                if (grid[i][j] == 1) {
                    dfs(i, j, grid);
                    max=Math.max(max,cur);
                }
            }
        }
        return max;
    }
    public void dfs(int i, int j, int[][] grid) {
        if (i < 0 || j < 0 || i > grid.length - 1 || j > grid[i].length - 1 || grid[i][j] == 0) {
            return;
        }
        grid[i][j] = 0;
        cur++;
        dfs(i - 1, j, grid);
        dfs(i, j + 1, grid);
        dfs(i + 1, j, grid);
        dfs(i, j - 1, grid);
    }
    long getCur=0;
    public int countIslands(int[][] grid, int k) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                getCur=0;
                if (grid[i][j]==1) {
                    DFS(i,j,grid);
                    if (getCur%k==0){
                      count++;
                    }
                }
            }
        }
        return count;
    }
    public void DFS(int i,int j,int[][]grid){
        if (i<0||i>grid.length-1||j<0||j>grid[i].length-1||grid[i][j]==0){
            return;
        }
        getCur+=grid[i][j];
        grid[i][j] = 0;
        DFS(i-1,j,grid);
        DFS(i,j+1,grid);
        DFS(i+1,j,grid);
        DFS(i,j-1,grid);
    }
    public int[] pondSizes(int[][] land) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < land.length; i++) {
            for (int j = 0; j < land[i].length; j++) {
                cur=0;
                if (land[i][j]==0) {
                    dfS(i,j,land);
                    if (cur!=0) {
                        list.add(cur);
                    }
                }
            }
        }
        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        Arrays.sort(res);
        return res;
    }
    public void dfS(int i,int j,int[][]land){
        if (i<0||i>land.length-1||j<0||j>land[i].length-1||land[i][j]!=0){
            return;
        }
        cur++;
        land[i][j] =-1;
        dfS(i-1,j,land);
        dfS(i,j+1,land);
        dfS(i+1,j,land);
        dfS(i,j-1,land);
        dfS(i+1,j+1,land);
        dfS(i+1,j-1,land);
        dfS(i-1,j+1,land);
        dfS(i-1,j-1,land);
    }
    public int largestArea(String[] grid) {
        char[][] space=new char[grid.length][grid[0].length()];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length(); j++) {
                space[i][j]=grid[i].charAt(j);
            }
        }
        for (int i = 0; i < space.length; i++) {
            char s=space[i][0];
            if (s!='0') {
                Dfs(i, 0, space, s);
            }
        }
        for (int i = 0; i < space.length; i++) {
            char s=space[i][space[0].length-1];
            if (s!='0') {
                Dfs(i, space[0].length - 1, space, s);
            }
        }
        for (int j = 0; j < space.length; j++) {
            char s=space[0][j];
            if (s!='0') {
                Dfs(0, j, space, s);
            }
        }
        for (int j = 0; j < space.length; j++) {
            char s=space[space.length-1][j];
            if (s!='0') {
                Dfs(space.length - 1, j, space, s);
            }
        }
        for (int i = 0; i < space.length; i++) {
            for (int j = 0; j < space[i].length; j++) {
                if (space[i][j]=='0'){
                    if (j+1<=space.length-1) {
                        Dfs(i, j + 1, space, space[i][j + 1]);
                    }
                    if (j-1>=0) {
                        Dfs(i, j - 1, space, space[i][j - 1]);
                    }
                    if (i+1<=space.length-1) {
                        Dfs(i + 1, j, space, space[i + 1][j]);
                    }
                    if (i-1>=0) {
                        Dfs(i - 1, j, space, space[i - 1][j]);
                    }
                }
            }
        }
        cur=0;
        int max=0;
        for (int i = 0; i < space.length; i++) {
            for (int j = 0; j < space[0].length; j++) {
                if (space[i][j]!='0'&&space[i][j]!='6') {
                    cur=0;
                    char s=space[i][j];
                    Dfs(i,j,space,s);
                    max=Math.max(max,cur);
                }
            }
        }
        return max;
    }
    public void Dfs(int i,int j,char[][]space,char s){
        if (i<0||i>space.length-1||j<0||j>space[i].length-1||space[i][j]!=s||space[i][j]=='0'||space[i][j]=='6'){
            return;
        }
        space[i][j]='6';
        cur++;
        Dfs(i,j+1,space,s);
        Dfs(i+1,j,space,s);
        Dfs(i,j-1,space,s);
        Dfs(i-1,j,space,s);
    }
    public int findMaxFish(int[][] grid) {
        int max=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                cur=0;
                if (grid[i][j]!=0) {
                    DFs(i,j,grid);
                    max=Math.max(max,cur);
                }
            }
        }
        return max;
    }
    //遍历一块，然后遍历过的变0，且加一下
    public void DFs(int i,int j,int[][]grid){
        if (i<0||i>grid.length-1||j<0||j>grid[i].length-1||grid[i][j]==0){
            return;
        }
        cur+=grid[i][j];
        grid[i][j]=0;
        DFs(i+1,j,grid);
        DFs(i-1,j,grid);
        DFs(i,j-1,grid);
        DFs(i,j+1,grid);
    }
    public int maxMoves(int[][] grid) {
        int max=0;

            for (int j = 0; j < grid.length; j++) {
                cur=0;
                DfS(j,0,grid,0);
                max=Math.max(max,cur);
            }

        return max;
    }
    public void DfS(int i,int j,int[][]grid,int pre){
        if (i<0||i>grid.length-1||j<0||j>grid[i].length-1||grid[i][j]<=pre){
            return;
        }
        cur=Math.max(cur,j);
        int temp=grid[i][j];
        grid[i][j]=0;
        DfS(i,j+1,grid,temp);
        DfS(i+1,j+1,grid,temp);
        DfS(i-1,j+1,grid,temp);
    }
    public int closedIsland(int[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            dFs(i,0,grid);
        }
        for (int i = 0; i < grid.length; i++) {
            dFs(i,grid[0].length-1,grid);
        }
        for (int j = 0; j < grid[0].length; j++) {
            dFs(0,j,grid);
        }
        for (int j = 0; j < grid[0].length; j++) {
            dFs(grid.length-1,j,grid);
        }
        int res=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j]==0){
                    res++;
                    dFs(i,j,grid);
                }
            }
        }
        return res;
    }
    public void dFs(int i,int j,int[][]grid){
        if (i<0||i>grid.length-1||j<0||j>grid[i].length-1||grid[i][j]==1){
            return;
        }
        grid[i][j]=1;
        dFs(i+1,j,grid);
        dFs(i-1,j,grid);
        dFs(i,j-1,grid);
        dFs(i,j+1,grid);
    }
    public void solve(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            if (board[i][0]=='O') {
                d_fs(i, 0, board, 'K');
            }
        }
        for (int i = 0; i < board.length; i++) {
            if (board[i][board[0].length - 1]=='O') {
                d_fs(i, board[0].length - 1, board, 'K');
            }
        }
        for (int j = 0; j < board[0].length; j++) {
            if (board[0][j]=='O') {
                d_fs(0, j, board, 'K');
            }
        }
        for (int j = 0; j < board[0].length; j++) {
            if (board[board.length-1][j]=='O') {
                d_fs(board.length - 1, j, board, 'K');
            }
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j]=='O'){
                    d_fs(i,j,board,'X');
                }
            }
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j]=='K'){
                    d_fs(i,j,board,'O');
                }
            }
        }
    }
    public void d_fs(int i,int j,char[][]grid,char target){
        if (i<0||i>grid.length-1||j<0||j>grid[i].length-1||grid[i][j]=='X'||grid[i][j]==target){
            return;
        }
        grid[i][j]=target;
        d_fs(i+1,j,grid,target);
        d_fs(i-1,j,grid,target);
        d_fs(i,j-1,grid,target);
        d_fs(i,j+1,grid,target);
    }
    boolean flag=true;
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int count = 0;
        for (int i = 0; i < grid1.length; i++) {
            for (int j = 0; j < grid1[i].length; j++) {
                if (grid2[i][j]==1) {
                    flag=true;
                    d_f_s(i,j,grid1,grid2);
                    if (flag){
                        count++;
                    }
                }
            }
        }
        return count;
    }
    public void d_f_s(int i,int j,int[][]grid1,int[][]grid2){
        if (i<0||i>grid1.length-1||j<0||j>grid1[i].length-1||grid2[i][j]==0){
            return;
        }
        grid2[i][j]=0;
        if (grid1[i][j]==0){
            flag=false;
        }
        d_f_s(i+1,j,grid1,grid2);
        d_f_s(i-1,j,grid1,grid2);
        d_f_s(i,j-1,grid1,grid2);
        d_f_s(i,j+1,grid1,grid2);
    }
    boolean arrived = false;
    boolean[][]visited;
    public boolean hasValidPath(int[][] grid) {
        visited= new boolean[grid.length][grid[0].length];
        if (grid[0][0] == 1) {
            df_s(0, 0, grid, 3);
        } else if (grid[0][0] == 2) {
            df_s(0, 0, grid, 0);
        } else if (grid[0][0] == 3) {
            df_s(0, 0, grid, 3);
        } else if (grid[0][0] == 4) {
            df_s(0, 0, grid, 1);
            if(!flag) {
                flag=true;
                df_s(0, 0, grid, 2);
            }
        } else if (grid[0][0] == 5) {
            return false;
        } else if (grid[0][0] == 6) {
            df_s(0, 0, grid, 0);
        }
        return flag&& arrived;
    }
    public void df_s(int i, int j, int[][] grid, int des) {
        if (i == grid.length - 1 && j == grid[0].length - 1) {
            arrived = true;
        }
        if (i < 0 || i > grid.length - 1 || j < 0 || j > grid[i].length - 1||visited[i][j]) {
            flag = false;
            return;
        }
        visited[i][j]=true;
        if (grid[i][j] == 1) {
            if (des == 3) {
                if (arrived) {
                    return;
                }
                df_s(i, j + 1, grid, 3);
            } else if (des == 1) {
                if (arrived) {
                    return;
                }
                df_s(i, j - 1, grid, 1);
            } else {
                flag = false;
                return;
            }
        } else if (grid[i][j] == 2) {
            if (des == 0) {
                if (arrived) {
                    return;
                }
                df_s(i + 1, j, grid, 0);
            } else if (des == 2) {
                if (arrived) {
                    return;
                }
                df_s(i - 1, j, grid, 2);
            } else {
                flag = false;
                return;
            }
        } else if (grid[i][j] == 3) {
            if (des == 3) {
                if (arrived) {
                    return;
                }
                df_s(i + 1, j, grid, 0);
            } else if (des == 2) {
                if (arrived) {
                    return;
                }
                df_s(i, j - 1, grid, 1);
            } else {
                flag = false;
                return;
            }
        } else if (grid[i][j] == 4) {
            if (des == 1) {
                if (arrived) {
                    return;
                }
                df_s(i + 1, j, grid, 0);
            } else if (des == 2) {
                if (arrived) {
                    return;
                }
                df_s(i, j + 1, grid, 3);
            } else {
                flag = false;
                return;
            }
        } else if (grid[i][j] == 5) {
            if (des == 3) {
                if (arrived) {
                    return;
                }
                df_s(i - 1, j, grid, 2);
            } else if (des == 0) {
                if (arrived) {
                    return;
                }
                df_s(i, j - 1, grid, 1);
            } else {
                flag = false;
                return;
            }
        } else if (grid[i][j] == 6) {
            if (des == 0) {
                if (arrived) {
                    return;
                }
                df_s(i, j + 1, grid, 3);
            } else if (des == 1) {
                if (arrived) {
                    return;
                }
                df_s(i, j - 1, grid, 2);
            } else {
                flag = false;
                return;
            }
        }
    }
}
//200. 岛屿数量
//        已解答
//中等
//        相关标签
//premium lock icon
//        相关企业
//给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。
//
//岛屿总是被水包围，并且每座岛屿只能由水平方向和/或竖直方向上相邻的陆地连接形成。
//
//此外，你可以假设该网格的四条边均被水包围。
//
//
//
//示例 1：
//
//输入：grid = [
//        ['1','1','1','1','0'],
//        ['1','1','0','1','0'],
//        ['1','1','0','0','0'],
//        ['0','0','0','0','0']
//        ]
//输出：1
//示例 2：
//
//输入：grid = [
//        ['1','1','0','0','0'],
//        ['1','1','0','0','0'],
//        ['0','0','1','0','0'],
//        ['0','0','0','1','1']
//        ]
//输出：3695. 岛屿的最大面积
//已解答
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个大小为 m x n 的二进制矩阵 grid 。
//
//岛屿 是由一些相邻的 1 (代表土地) 构成的组合，这里的「相邻」要求两个 1 必须在 水平或者竖直的四个方向上 相邻。你可以假设 grid 的四个边缘都被 0（代表水）包围着。
//
//岛屿的面积是岛上值为 1 的单元格的数目。
//
//计算并返回 grid 中最大的岛屿面积。如果没有岛屿，则返回面积为 0 。3619. 总价值可以被 K 整除的岛屿数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个 m x n 的矩阵 grid 和一个正整数 k。一个 岛屿 是由 正 整数（表示陆地）组成的，并且陆地间 四周 连通（水平或垂直）。
//
//一个岛屿的总价值是该岛屿中所有单元格的值之和。
//
//返回总价值可以被 k 整除 的岛屿数量。面试题 16.19. 水域大小
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//你有一个用于表示一片土地的整数矩阵land，该矩阵中每个点的值代表对应地点的海拔高度。若值为0则表示水域。由垂直、水平或对角连接的水域为池塘。池塘的大小是指相连接的水域的个数。编写一个方法来计算矩阵中所有池塘的大小，返回值需要从小到大排序。
//
//示例：
//
//输入：
//[
//  [0,2,1,0],
//  [0,1,0,1],
//  [1,1,0,1],
//  [0,1,0,1]
//]
//输出： [1,2,4]
//提示：
//
//0 < len(land) <= 1000
//0 < len(land[i]) <= 1000LCS 03. 主题空间
//中等
//相关标签
//premium lock icon
//相关企业
//「以扣会友」线下活动所在场地由若干主题空间与走廊组成，场地的地图记作由一维字符串型数组 grid，字符串中仅包含 "0"～"5" 这 6 个字符。地图上每一个字符代表面积为 1 的区域，其中 "0" 表示走廊，其他字符表示主题空间。相同且连续（连续指上、下、左、右四个方向连接）的字符组成同一个主题空间。
//
//假如整个 grid 区域的外侧均为走廊。请问，不与走廊直接相邻的主题空间的最大面积是多少？如果不存在这样的空间请返回 0。2658. 网格图中鱼的最大数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始大小为 m x n 的二维整数数组 grid ，其中下标在 (r, c) 处的整数表示：
//
//如果 grid[r][c] = 0 ，那么它是一块 陆地 。
//如果 grid[r][c] > 0 ，那么它是一块 水域 ，且包含 grid[r][c] 条鱼。
//一位渔夫可以从任意 水域 格子 (r, c) 出发，然后执行以下操作任意次：
//
//捕捞格子 (r, c) 处所有的鱼，或者
//移动到相邻的 水域 格子。
//请你返回渔夫最优策略下， 最多 可以捕捞多少条鱼。如果没有水域格子，请你返回 0 。
//
//格子 (r, c) 相邻 的格子为 (r, c + 1) ，(r, c - 1) ，(r + 1, c) 和 (r - 1, c) ，前提是相邻格子在网格图内。2684. 矩阵中移动的最大次数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始、大小为 m x n 的矩阵 grid ，矩阵由若干 正 整数组成。
//
//你可以从矩阵第一列中的 任一 单元格出发，按以下方式遍历 grid ：
//
//从单元格 (row, col) 可以移动到 (row - 1, col + 1)、(row, col + 1) 和 (row + 1, col + 1) 三个单元格中任一满足值 严格 大于当前单元格的单元格。
//返回你在矩阵中能够 移动 的 最大 次数。1254. 统计封闭岛屿的数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//二维矩阵 grid 由 0 （土地）和 1 （水）组成。岛是由最大的4个方向连通的 0 组成的群，封闭岛是一个 完全 由1包围（左、上、右、下）的岛。
//
//请返回 封闭岛屿 的数目130. 被围绕的区域
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个 m x n 的矩阵 board ，由若干字符 'X' 和 'O' 组成，捕获 所有 被围绕的区域：
//
//连接：一个单元格与水平或垂直方向上相邻的单元格连接。
//区域：连接所有 'O' 的单元格来形成一个区域。
//围绕：如果您可以用 'X' 单元格 连接这个区域，并且区域中没有任何单元格位于 board 边缘，则该区域被 'X' 单元格围绕。
//通过 原地 将输入矩阵中的所有 'O' 替换为 'X' 来 捕获被围绕的区域。你不需要返回任何值。1905. 统计子岛屿
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个 m x n 的二进制矩阵 grid1 和 grid2 ，它们只包含 0 （表示水域）和 1 （表示陆地）。一个 岛屿 是由 四个方向 （水平或者竖直）上相邻的 1 组成的区域。任何矩阵以外的区域都视为水域。
//
//如果 grid2 的一个岛屿，被 grid1 的一个岛屿 完全 包含，也就是说 grid2 中该岛屿的每一个格子都被 grid1 中同一个岛屿完全包含，那么我们称 grid2 中的这个岛屿为 子岛屿 。
//
//请你返回 grid2 中 子岛屿 的 数目 。1391. 检查网格中是否存在有效路径
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个 m x n 的网格 grid。网格里的每个单元都代表一条街道。grid[i][j] 的街道可以是：
//
//1 表示连接左单元格和右单元格的街道。
//2 表示连接上单元格和下单元格的街道。
//3 表示连接左单元格和下单元格的街道。
//4 表示连接右单元格和下单元格的街道。
//5 表示连接左单元格和上单元格的街道。
//6 表示连接右单元格和上单元格的街道。