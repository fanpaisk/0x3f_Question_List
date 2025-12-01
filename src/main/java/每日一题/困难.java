package 每日一题;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class 困难 {
    public int minNumberOperations(int[] target) {
        int[] dp = new int[target.length];
        dp[0] = target[0];
        for (int i = 1; i < target.length; i++) {
            if (target[i] <= target[i - 1]) {
                dp[i] = dp[i - 1];
            } else {
                dp[i] = dp[i - 1] + target[i] - target[i - 1];
            }
        }
        return dp[target.length - 1];
    }

    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);
        Set<Integer> hashSet = new HashSet<>();
        int res = 0;
        int need = 2;
        for (int i = 0; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            need=2;
            if (hashSet.contains(start)) {
                need--;
            }
            if (hashSet.contains(start+1)) {
                need--;
            }
            if (need==1){
                hashSet.add(end);
                res++;
            }else if (need==2){
                hashSet.add(end);
                hashSet.add(end-1);
                res+=2;
            }
        }
        return res;
    }
//    public int intersectionSizeTwo(int[][] intervals) {
//        Arrays.sort(intervals, (o1, o2) -> o1[0] - o2[0]);
//        Set<Integer> hashSet = new HashSet<>();
//        int res = 0;
//        int need = 2;
//        int i=0;
//        int j=0;
//        while (i<intervals.length-1) {
//            j=i+1;
//            while (j<intervals.length&&intervals[i][1]>=intervals[j][0]){
//                j++;
//            }
//            j--;
//            if (i==j) {
//                res += need;
//                need = 2;
//                i++;
//            } else if (j>i) {
//                if (intervals[i][1] - intervals[j][0] == 0) {
//                    res += need;
//                    if (need == 0) {
//                        need = 2;
//                    } else {
//                        need = 1;
//                    }
//                    i=j;
//                } else if (intervals[i][1] - intervals[j][0] > 0) {
//                    res+=need;
//                    if (need == 0) {
//                        need = 2;
//                    }else if (need == 1) {
//                        need=1;
//                    }else {
//                        need=0;
//                    }
//                    i=j;
//                }
//            }
//        }
//        res+=need;
//        return res;
//    }

    public int numberOfPaths(int[][] grid, int k) {
        long[][][] dp = new long[grid.length][grid[0].length][k];
        dp[0][0][grid[0][0]%k] = 1;
        for (int i = 1; i < grid.length; i++) {
            for (int t = 0; t < k; t++) {
                dp[i][0][(grid[i][0]+t)%k] = dp[i-1][0][t];
            }
        }
        for (int j = 1; j < grid[0].length; j++) {
            for (int t = 0; t < k; t++) {
                dp[0][j][(grid[0][j]+t)%k] = dp[0][j-1][t];
            }
        }
        for (int i = 1; i < grid.length; i++) {
            for (int j = 1; j < grid[0].length; j++) {
                for (int t = 0; t < k; t++) {
                    dp[i][j][(grid[i][j]+t)%k]=dp[i-1][j][t]+dp[i][j-1][t];
                }
            }
        }
        return (int) dp[grid.length-1][grid[0].length-1][0];
    }
}
//1526. 形成目标数组的子数组最少增加次数
//        困难
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数数组 target 和一个数组 initial ，initial 数组与 target  数组有同样的维度，且一开始全部为 0 。
//
//请你返回从 initial 得到  target 的最少操作次数，每次操作需遵循以下规则：
//
//在 initial 中选择 任意 子数组，并将子数组中每个元素增加 1 。
//答案保证在 32 位有符号整数以内。
//
//
//
//示例 1：
//
//输入：target = [1,2,3,2,1]
//输出：3
//解释：我们需要至少 3 次操作从 intial 数组得到 target 数组。
//        [0,0,0,0,0] 将下标为 0 到 4 的元素（包含二者）加 1 。
//        [1,1,1,1,1] 将下标为 1 到 3 的元素（包含二者）加 1 。
//        [1,2,2,2,1] 将下表为 2 的元素增加 1 。
//        [1,2,3,2,1] 得到了目标数组。757. 设置交集大小至少为2
//困难
//相关标签
//premium lock icon
//相关企业
//给你一个二维整数数组 intervals ，其中 intervals[i] = [starti, endi] 表示从 starti 到 endi 的所有整数，包括 starti 和 endi 。
//
//包含集合 是一个名为 nums 的数组，并满足 intervals 中的每个区间都 至少 有 两个 整数在 nums 中。
//
//例如，如果 intervals = [[1,3], [3,7], [8,9]] ，那么 [1,2,4,7,8,9] 和 [2,3,4,8,9] 都符合 包含集合 的定义。
//返回包含集合可能的最小大小。

//1627. 带阈值的图连通性
//困难
//相关标签
//premium lock icon
//相关企业
//提示
//有 n 座城市，编号从 1 到 n 。编号为 x 和 y 的两座城市直接连通的前提是： x 和 y 的公因数中，至少有一个 严格大于 某个阈值 threshold 。更正式地说，如果存在整数 z ，且满足以下所有条件，则编号 x 和 y 的城市之间有一条道路：
//
//x % z == 0
//y % z == 0
//z > threshold
//给你两个整数 n 和 threshold ，以及一个待查询数组，请你判断每个查询 queries[i] = [ai, bi] 指向的城市 ai 和 bi 是否连通（即，它们之间是否存在一条路径）。
//
//返回数组 answer ，其中answer.length == queries.length 。如果第 i 个查询中指向的城市 ai 和 bi 连通，则 answer[i] 为 true ；如果不连通，则 answer[i] 为 false 。