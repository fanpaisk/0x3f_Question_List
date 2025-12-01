package E前缀和;

import java.util.PriorityQueue;

public class 二维前缀和 {
    //TODO 二维前缀和计算
    int[][]sum;
    public 二维前缀和(int[][] matrix) {
        sum = new int[matrix.length + 1][matrix[0].length + 1];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j <matrix[0].length ; j++) {
                sum[i+1][j+1]=sum[i+1][j]+sum[i][j+1]-sum[i][j]+matrix[i][j];
            }
        }
    }
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return sum[row2+1][col2+1]-sum[row2+1][col1]-sum[row1][col2+1]+sum[row1][col1];
    }
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int[][] sum = new int[mat.length + 1][mat[0].length + 1];
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                sum[i+1][j+1]=sum[i+1][j]+sum[i][j+1]-sum[i][j]+mat[i][j];
            }
        }
        int[][] answer = new int[mat.length][mat[0].length];
        for (int i = 0; i < answer.length; i++) {
            for (int j = 0; j < answer[0].length; j++) {
                int x1= Math.max(i - k, 0);
                int y1=Math.max(j-k,0);
                int x2= Math.min(i + k, mat.length - 1);
                int y2=Math.min(j+k,mat[0].length-1);
                answer[i][j]=sum[x2+1][y2+1]-sum[x2+1][y1]-sum[x1][y2+1]+sum[x1][y1];
            }
        }
        return answer;
    }
    public int countSubmatrices(int[][] grid, int k) {
        int[][] s = new int[grid.length + 1][grid[0].length + 1];
        int res=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                s[i+1][j+1]=s[i+1][j]+s[i][j+1]-s[i][j]+grid[i][j];
                if (s[i+1][j+1]<=k){
                  res++;
                }
            }
        }
        return res;
    }
    public int kthLargestValue(int[][] matrix, int k) {
        int[][] s = new int[matrix.length + 1][matrix[0].length + 1];
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a,b)->b-a);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                s[i+1][j+1]=s[i+1][j]^s[i][j+1]^s[i][j]^matrix[i][j];
                priorityQueue.add(s[i+1][j+1]);
            }
        }
        for (int i = 0; i < k-1; i++) {
            priorityQueue.poll();
        }
        return priorityQueue.remove();
    }
    public int numberOfSubmatrices(char[][] grid) {
        int[][] sX = new int[grid.length + 1][grid[0].length + 1];
        int[][] sY = new int[grid.length + 1][grid[0].length + 1];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j]=='X'){
                    sX[i+1][j+1]=sX[i+1][j]+sX[i][j+1]-sX[i][j]+1;
                }else {
                    sX[i+1][j+1]=sX[i+1][j]+sX[i][j+1]-sX[i][j];
                }
            }
        }
        int res=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j]=='Y'){
                    sY[i+1][j+1]=sY[i+1][j]+sY[i][j+1]-sY[i][j]+1;
                }else {
                    sY[i+1][j+1]=sY[i+1][j]+sY[i][j+1]-sY[i][j];
                }
                if (sY[i+1][j+1]!=0&&sY[i+1][j+1]==sX[i+1][j+1]){
                    res++;
                }
            }
        }
        return res;
    }
}
//304. 二维区域和检索 - 矩阵不可变
//        已解答
//中等
//        相关标签
//premium lock icon
//        相关企业
//给定一个二维矩阵 matrix，以下类型的多个请求：
//
//计算其子矩形范围内元素的总和，该子矩阵的 左上角 为 (row1, col1) ，右下角 为 (row2, col2) 。
//实现 NumMatrix 类：
//
//NumMatrix(int[][] matrix) 给定整数矩阵 matrix 进行初始化
//int sumRegion(int row1, int col1, int row2, int col2) 返回 左上角 (row1, col1) 、右下角 (row2, col2) 所描述的子矩阵的元素 总和 。
////1314. 矩阵区域和
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个 m x n 的矩阵 mat 和一个整数 k ，请你返回一个矩阵 answer ，其中每个 answer[i][j] 是所有满足下述条件的元素 mat[r][c] 的和：
//
//i - k <= r <= i + k,
//j - k <= c <= j + k 且
//        (r, c) 在矩阵内。
//
//
//示例 1：
//
//输入：mat = [[1,2,3],[4,5,6],[7,8,9]], k = 1
//输出：[[12,21,16],[27,45,33],[24,39,28]]
//示例 2：
//
//输入：mat = [[1,2,3],[4,5,6],[7,8,9]], k = 2
//输出：[[45,45,45],[45,45,45],[45,45,45]]3070. 元素和小于等于 k 的子矩阵的数目
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个下标从 0 开始的整数矩阵 grid 和一个整数 k。
//
//返回包含 grid 左上角元素、元素和小于或等于 k 的 子矩阵的数目。
//
//
//
//示例 1：
//
//
//输入：grid = [[7,6,3],[6,6,1]], k = 18
//输出：4
//解释：如上图所示，只有 4 个子矩阵满足：包含 grid 的左上角元素，并且元素和小于或等于 18 。1738. 找出第 K 大的异或坐标值
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二维矩阵 matrix 和一个整数 k ，矩阵大小为 m x n 由非负整数组成。
//
//矩阵中坐标 (a, b) 的 目标值 可以通过对所有元素 matrix[i][j] 执行异或运算得到，其中 i 和 j 满足 0 <= i <= a < m 且 0 <= j <= b < n（下标从 0 开始计数）。
//
//请你找出 matrix 的所有坐标中第 k 大的目标值（k 的值从 1 开始计数）。

