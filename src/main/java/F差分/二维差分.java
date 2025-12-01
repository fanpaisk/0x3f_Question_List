package F差分;

public class 二维差分 {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] arr = new int[n+2][n+2];
        for (int i = 0; i < queries.length; i++) {
            arr[queries[i][0]+1][queries[i][1]+1]++;
            arr[queries[i][0]+1][queries[i][3]+2]--;
            arr[queries[i][2]+2][queries[i][1]+1]--;
            arr[queries[i][2]+2][queries[i][3]+2]++;
        }
        int[][] res = new int[n][n];
        for (int i = 1; i < arr.length-1; i++) {
            for (int j = 1; j < arr[0].length-1; j++) {
                arr[i][j]+=arr[i-1][j]+arr[i][j-1]-arr[i-1][j-1] ;
                res[i-1][j-1] = arr[i][j];
            }
        }
        return res;
    }

}
//2536. 子矩阵元素加 1
//中等
//        相关标签
//premium lock icon
//        相关企业
//提示
//给你一个正整数 n ，表示最初有一个 n x n 、下标从 0 开始的整数矩阵 mat ，矩阵中填满了 0 。
//
//另给你一个二维整数数组 query 。针对每个查询 query[i] = [row1i, col1i, row2i, col2i] ，请你执行下述操作：
//
//找出 左上角 为 (row1i, col1i) 且 右下角 为 (row2i, col2i) 的子矩阵，将子矩阵中的 每个元素 加 1 。也就是给所有满足 row1i <= x <= row2i 和 col1i <= y <= col2i 的 mat[x][y] 加 1 。
//返回执行完所有操作后得到的矩阵 mat 。
//
//
//
//示例 1：
//
//
//
//输入：n = 3, queries = [[1,1,2,2],[0,0,1,1]]
//输出：[[1,1,0],[1,2,1],[0,1,1]]
//解释：上图所展示的分别是：初始矩阵、执行完第一个操作后的矩阵、执行完第二个操作后的矩阵。
//        - 第一个操作：将左上角为 (1, 1) 且右下角为 (2, 2) 的子矩阵中的每个元素加 1 。
//        - 第二个操作：将左上角为 (0, 0) 且右下角为 (1, 1) 的子矩阵中的每个元素加 1 。
