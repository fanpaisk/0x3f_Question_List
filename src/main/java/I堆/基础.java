package I堆;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class 基础 {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> o2 - o1);
        for (int stone : stones) {
            priorityQueue.add(stone);
        }
        while (priorityQueue.size() > 1) {
            Integer y = priorityQueue.remove();
            Integer x = priorityQueue.remove();
            if (y > x) {
                priorityQueue.add(y-x);
            }
        }
        if (priorityQueue.isEmpty()) {
            return 0;
        }
        return priorityQueue.remove();
    }
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a,b)-> b-a);
        for (int gift : gifts) {
            priorityQueue.add(gift);
        }
        for (int i = 0; i < k; i++) {
            Integer remove = priorityQueue.remove();
            double sqrt = Math.sqrt(remove);
            priorityQueue.add((int)sqrt);
        }
        int sum = 0;
        while (!priorityQueue.isEmpty()) {
            sum += priorityQueue.remove();
        }
        return sum;
    }
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> priorityQueue = new PriorityQueue<>();
        for (int num : nums) {
            priorityQueue.add((long) num);
        }
        int res = 0;
        while (priorityQueue.size() >= 2 && priorityQueue.peek() < k) {
            Long a = priorityQueue.remove();
            Long b = priorityQueue.remove();
            long c=Math.min(a, b) * 2 + Math.max(a, b);
            priorityQueue.add(c);
            res++;
        }
        return res;
    }
    public int[] resultsArray(int[][] queries, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a,b)-> b-a);
        int[] arr = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int len=Math.abs(queries[i][0])+Math.abs(queries[i][1]);
            priorityQueue.add(len);
            if (priorityQueue.size()<k){
                arr[i]=-1;
                continue;
            }
            if (priorityQueue.size()==k+1){
                priorityQueue.remove();
            }
            arr[i]=priorityQueue.peek();
        }
        return arr;
    }
//    public int minStoneSum(int[] piles, int k) {
//    }
    PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
    public 基础(int n) {
        for (int i = 1; i <= n; i++) {
            priorityQueue.add(i);
        }
    }

    public int reserve() {
        return priorityQueue.remove();
    }

    public void unreserve(int seatNumber) {
        priorityQueue.add(seatNumber);
    }

    public int halveArray(int[] nums) {
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        double target = (double) sum / 2;
        PriorityQueue<Double> priorityQueue = new PriorityQueue<>((a,b)-> (int) (b-a));
        for (int i = 0; i < nums.length; i++) {
            priorityQueue.add((double) nums[i]);
        }
        double nub=0;
        int count = 0;
        while (nub<target) {
            Double remove = priorityQueue.remove();
            nub+=remove/2;
            count++;
            priorityQueue.add(remove/2);
        }
        return count;
    }
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int num : nums) {
            priorityQueue.add(num);
        }
        long m = 1;
        for (int i = 0; i < k; i++) {
            Integer remove = priorityQueue.remove();
            priorityQueue.add(remove+1);
        }
        int size=priorityQueue.size();
        for (int i = 0; i < size; i++) {
            m=m*priorityQueue.remove()%1000000007;
        }
        return (int) m;
    }
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        PriorityQueue<long[]> priorityQueue = new PriorityQueue<>(
                Comparator.comparingLong((long[] a) -> a[0])
                         .thenComparingLong(a -> a[2]));
        for (int i = 0; i < workerTimes.length; i++) {
            priorityQueue.add(new long[] {workerTimes[i], workerTimes[i],1,0});
        }
        int count = mountainHeight;
        long time= 0;
        for (int i = 0; i < count; i++) {
            long[] remove = priorityQueue.remove();
            remove[3]+=remove[1]*remove[2];
            priorityQueue.add(new long[] {remove[3]+remove[1]*(remove[2]+1), remove[1], remove[2]+1,remove[3]});
        }
        while (!priorityQueue.isEmpty()){
            long[] remove = priorityQueue.remove();
            time=Math.max(time,remove[3]);
        }
        return time;
    }
}
//1046. 最后一块石头的重量
//        简单
//相关标签
//premium lock icon
//        相关企业
//提示
//有一堆石头，每块石头的重量都是正整数。
//
//每一回合，从中选出两块 最重的 石头，然后将它们一起粉碎。假设石头的重量分别为 x 和 y，且 x <= y。那么粉碎的可能结果如下：
//
//如果 x == y，那么两块石头都会被完全粉碎；
//如果 x != y，那么重量为 x 的石头将会完全粉碎，而重量为 y 的石头新重量为 y-x。
//最后，最多只会剩下一块石头。返回此石头的重量。如果没有石头剩下，就返回 0。2558. 从数量最多的堆取走礼物
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 gifts ，表示各堆礼物的数量。每一秒，你需要执行以下操作：
//
//选择礼物数量最多的那一堆。
//如果不止一堆都符合礼物数量最多，从中选择任一堆即可。
//将堆中的礼物数量减少到堆中原来礼物数量的平方根，向下取整。
//返回在 k 秒后剩下的礼物数量。
//
//
//
//示例 1：
//
//输入：gifts = [25,64,9,4,100], k = 4
//输出：29
//解释：
//按下述方式取走礼物：
//- 在第一秒，选中最后一堆，剩下 10 个礼物。
//- 接着第二秒选中第二堆礼物，剩下 8 个礼物。
//- 然后选中第一堆礼物，剩下 5 个礼物。
//- 最后，再次选中最后一堆礼物，剩下 3 个礼物。
//最后剩下的礼物数量分别是 [5,8,9,4,3] ，所以，剩下礼物的总数量是 29 。3066. 超过阈值的最少操作数 II
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始的整数数组 nums 和一个整数 k 。
//
//你可以对 nums 执行一些操作，在一次操作中，你可以：
//
//选择 nums 中 最小 的两个整数 x 和 y 。
//将 x 和 y 从 nums 中删除。
//将 min(x, y) * 2 + max(x, y) 添加到数组中的任意位置。
//注意，只有当 nums 至少 包含两个元素时，你才可以执行以上操作。
//
//你需要使数组中的所有元素都 大于或等于 k ，请你返回需要的 最少 操作次数。
//
//
//
//示例 1：
//
//输入：nums = [2,11,10,1,3], k = 10
//
//输出：2
//
//解释：
//
//第一次操作中，我们删除元素 1 和 2 ，然后添加 1 * 2 + 2 到 nums 中，nums 变为 [4, 11, 10, 3] 。
//第二次操作中，我们删除元素 3 和 4 ，然后添加 3 * 2 + 4 到 nums 中，nums 变为 [10, 11, 10] 。
//此时，数组中的所有元素都大于等于 10 ，所以我们停止操作。
//
//可以证明使数组中所有元素都大于等于 10 需要的最少操作次数为 2 。3275. 第 K 近障碍物查询
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//有一个无限大的二维平面。
//
//给你一个正整数 k ，同时给你一个二维数组 queries ，包含一系列查询：
//
//queries[i] = [x, y] ：在平面上坐标 (x, y) 处建一个障碍物，数据保证之前的查询 不会 在这个坐标处建立任何障碍物。
//每次查询后，你需要找到离原点第 k 近 障碍物到原点的 距离 。
//
//请你返回一个整数数组 results ，其中 results[i] 表示建立第 i 个障碍物以后，离原地第 k 近障碍物距离原点的距离。如果少于 k 个障碍物，results[i] == -1 。
//
//注意，一开始 没有 任何障碍物。
//
//坐标在 (x, y) 处的点距离原点的距离定义为 |x| + |y| 。1962. 移除石子使总数最小
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 piles ，数组 下标从 0 开始 ，其中 piles[i] 表示第 i 堆石子中的石子数量。另给你一个整数 k ，请你执行下述操作 恰好 k 次：
//
//选出任一石子堆 piles[i] ，并从中 移除 floor(piles[i] / 2) 颗石子。
//注意：你可以对 同一堆 石子多次执行此操作。
//
//返回执行 k 次操作后，剩下石子的 最小 总数。
//
//floor(x) 为 小于 或 等于 x 的 最大 整数。（即，对 x 向下取整）。1845. 座位预约管理系统
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//请你设计一个管理 n 个座位预约的系统，座位编号从 1 到 n 。
//
//请你实现 SeatManager 类：
//
//SeatManager(int n) 初始化一个 SeatManager 对象，它管理从 1 到 n 编号的 n 个座位。所有座位初始都是可预约的。
//int reserve() 返回可以预约座位的 最小编号 ，此座位变为不可预约。
//void unreserve(int seatNumber) 将给定编号 seatNumber 对应的座位变成可以预约。2208. 将数组和减半的最少操作次数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个正整数数组 nums 。每一次操作中，你可以从 nums 中选择 任意 一个数并将它减小到 恰好 一半。（注意，在后续操作中你可以对减半过的数继续执行操作）
//
//请你返回将 nums 数组和 至少 减少一半的 最少 操作数。
//
//
//
//示例 1：
//
//输入：nums = [5,19,8,1]
//输出：3
//解释：初始 nums 的和为 5 + 19 + 8 + 1 = 33 。
//以下是将数组和减少至少一半的一种方法：
//选择数字 19 并减小为 9.5 。
//选择数字 9.5 并减小为 4.75 。
//选择数字 8 并减小为 4 。
//最终数组为 [5, 4.75, 4, 1] ，和为 5 + 4.75 + 4 + 1 = 14.75 。
//nums 的和减小了 33 - 14.75 = 18.25 ，减小的部分超过了初始数组和的一半，18.25 >= 33/2 = 16.5 。
//我们需要 3 个操作实现题目要求，所以返回 3 。
//可以证明，无法通过少于 3 个操作使数组和减少至少一半。2233. K 次增加后的最大乘积
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个非负整数数组 nums 和一个整数 k 。每次操作，你可以选择 nums 中 任一 元素并将它 增加 1 。
//
//请你返回 至多 k 次操作后，能得到的 nums的 最大乘积 。由于答案可能很大，请你将答案对 109 + 7 取余后返回。3296. 移山所需的最少秒数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数 mountainHeight 表示山的高度。
//
//同时给你一个整数数组 workerTimes，表示工人们的工作时间（单位：秒）。
//
//工人们需要 同时 进行工作以 降低 山的高度。对于工人 i :
//
//山的高度降低 x，需要花费 workerTimes[i] + workerTimes[i] * 2 + ... + workerTimes[i] * x 秒。例如：
//山的高度降低 1，需要 workerTimes[i] 秒。
//山的高度降低 2，需要 workerTimes[i] + workerTimes[i] * 2 秒，依此类推。
//返回一个整数，表示工人们使山的高度降低到 0 所需的 最少 秒数。
