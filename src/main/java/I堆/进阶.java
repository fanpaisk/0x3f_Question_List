package I堆;

import java.util.Arrays;
import java.util.PriorityQueue;

public class 进阶 {
    public long maxSpending(int[][] values) {
        int[] arr = new int[values.length * values[0].length];
        int index = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values[0].length; j++) {
                arr[index++] = values[i][j];
            }
        }
        Arrays.sort(arr);
        long sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+= (long) arr[i] *(i+1);
        }
        return sum;
    }
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) {
                       return Integer.compare(a[0], b[0]);
                  }
                return Integer.compare(a[1], b[1]);
            });
        PriorityQueue<Integer> heap = new PriorityQueue<>((a,b)->(b-a));
        for (int i = 0; i < profits.length; i++) {
            priorityQueue.add(new int[]{capital[i],profits[i]});
        }
        int res=0;
        while (k>0) {
            while (!priorityQueue.isEmpty()&&w>=priorityQueue.peek()[0]){
                int[] remove = priorityQueue.remove();
                heap.add(remove[1]);
            }
            if (!heap.isEmpty()) {
                Integer remove = heap.remove();
                w += remove;
                res += remove;
                k--;
            }else {
                break;
            }
        }
        return res;
    }
    public int swimInWater(int[][] grid) {
        int max=0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j]>max) {
                    max = grid[i][j];
                }
            }
        }
        int left=-1;
        int right=max+1;
        while (left+1<right){
            int mid=left+(right-left)/2;
            if (check(mid,grid,0,0)){
                right=mid;
            }else {
                left=mid;
            }
        }
        return right;
    }
    public boolean check(int mid,int[][]grid,int i,int j){
        boolean[][]visited=new boolean[grid.length][grid[0].length];
        dfs(grid,i,j,mid,visited);
        return visited[grid.length-1][grid[0].length-1];
    }
    public void dfs(int[][] grid,int i,int j,int mid,boolean[][]visited){
        if (i<0||i>=grid.length||j<0||j>=grid[0].length||grid[i][j]>mid||visited[i][j]){
            return;
        }
        visited[i][j]=true;
        dfs(grid,i+1,j,mid,visited);
        dfs(grid,i-1,j,mid,visited);
        dfs(grid,i,j-1,mid,visited);
        dfs(grid,i,j+1,mid,visited);
    }
}
//2931. 购买物品的最大开销
//        困难
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个下标从 0 开始大小为 m * n 的整数矩阵 values ，表示 m 个不同商店里 m * n 件不同的物品。每个商店有 n 件物品，第 i 个商店的第 j 件物品的价值为 values[i][j] 。除此以外，第 i 个商店的物品已经按照价值非递增排好序了，也就是说对于所有 0 <= j < n - 1 都有 values[i][j] >= values[i][j + 1] 。
//
//每一天，你可以在一个商店里购买一件物品。具体来说，在第 d 天，你可以：
//
//选择商店 i 。
//购买数组中最右边的物品 j ，开销为 values[i][j] * d 。换句话说，选择该商店中还没购买过的物品中最大的下标 j ，并且花费 values[i][j] * d 去购买。
//注意，所有物品都视为不同的物品。比方说如果你已经从商店 1 购买了物品 0 ，你还可以在别的商店里购买其他商店的物品 0 。
//
//请你返回购买所有 m * n 件物品需要的 最大开销 。502. IPO
//困难
//相关标签
//premium lock icon
//相关企业
//假设 力扣（LeetCode）即将开始 IPO 。为了以更高的价格将股票卖给风险投资公司，力扣 希望在 IPO 之前开展一些项目以增加其资本。 由于资源有限，它只能在 IPO 之前完成最多 k 个不同的项目。帮助 力扣 设计完成最多 k 个不同项目后得到最大总资本的方式。
//
//给你 n 个项目。对于每个项目 i ，它都有一个纯利润 profits[i] ，和启动该项目需要的最小资本 capital[i] 。
//
//最初，你的资本为 w 。当你完成一个项目时，你将获得纯利润，且利润将被添加到你的总资本中。
//
//总而言之，从给定项目中选择 最多 k 个不同项目的列表，以 最大化最终资本 ，并输出最终可获得的最多资本。
//
//答案保证在 32 位有符号整数范围内。778. 水位上升的泳池中游泳
//困难
//相关标签
//premium lock icon
//相关企业
//提示
//在一个 n x n 的整数矩阵 grid 中，每一个方格的值 grid[i][j] 表示位置 (i, j) 的平台高度。
//
//当开始下雨时，在时间为 t 时，水池中的水位为 t 。你可以从一个平台游向四周相邻的任意一个平台，但是前提是此时水位必须同时淹没这两个平台。假定你可以瞬间移动无限距离，也就是默认在方格内部游动是不耗时的。当然，在你游泳的时候你必须待在坐标方格里面。
//
//你从坐标方格的左上平台 (0，0) 出发。返回 你到达坐标方格的右下平台 (n-1, n-1) 所需的最少时间 。