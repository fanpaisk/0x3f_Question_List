package C二分算法;

import java.util.Arrays;
import java.util.HashMap;

public class 二分答案 {
    //TODO 检查方法
    //TODO 越大越合法
    public boolean check(int mid,int[] nums,int threshold) {
        int sum = 0;
        for(int i=0;i<nums.length;i++) {
               sum+=(nums[i]+mid-1)/mid;
               if(sum>threshold) {
                   return false;
               }
        }
        return true;
    }
    public boolean check(long mid, int[] nums, double threshold) {
        double sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i!=nums.length-1) {
                sum+= Math.ceil((double)nums[i]/mid);
            }else {
                sum += (double) nums[i] /mid;
            }
            if (sum > threshold) {
                return false;
            }
        }
        return true;
    }
    public boolean check(long mid,int[] nums,int threshold) {
        long sum = 0;
        for(int i=0;i<nums.length;i++) {
            sum += mid/nums[i];
            if(sum >= threshold) {
                return true;
            }
        }
        return false;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (max<nums[i]){
                max = nums[i];
            }
        }
        int l=0,r=max+1;
        while (l+1<r){
            int mid = l+(r-l)/2;
            if (check(mid,nums,threshold)){
                r = mid;
            }else {
                l = mid;
            }
        }
        return r;
    }
    public long minimumTime(int[] time, int totalTrips) {
        Arrays.sort(time);
        long r= (long) time[0] *totalTrips+1;
        long l=0;
        while (l+1<r){
            long mid = l+(r-l)/2;
            if (check(mid,time,totalTrips)){
                r = mid;
            }else {
                l = mid;
            }
        }
        return r;
    }
    //TODO 避免浮点数！！！
    public int minSpeedOnTime(int[] dist, double hour) {
        int maxD=0;
        for(int i=0;i<dist.length;i++) {
            if (maxD<dist[i]) {
                maxD=dist[i];
            }
        }
        int l=0;
        int r=Integer.MAX_VALUE ;
        double m=0;
        boolean flag=false;
        for (int i=0;i<dist.length;i++) {
            if (i!=dist.length-1) {
                m+= Math.ceil((double)dist[i]/(r-1));
            }else {
                m += (double) dist[i] /(r-1);
            }
        }
        if (m<=hour){
            flag=true;
        }
        if (!flag){
            return -1;
        }
        while (l+1<r){
            int mid = l+(r-l)/2;
            if (check(mid,dist,hour)){
                r = mid;
            }else{
                l = mid;
            }
        }
        return (int) r;
    }
    //TODO 越小越合法
    public int hIndex(int[] citations) {
        int l=0,r=citations.length+1;
        while(l+1<r){
            int mid=l+(r-l)/2;
            if(check(mid,citations)){
                l=mid;
            }else{
                r=mid;
            }
        }
        return l;
    }
    public boolean check(int mid,int[]citations){
        int sum=0;
        for(int i=0;i<citations.length;i++){
            if(citations[i]>=mid){
                sum++;
            }
        }
        return sum>=mid;
    }
    public int maximumCandies(int[] candies, long k) {
        int max=0;
        for(int i=0;i<candies.length;i++){
            if(candies[i]>max){
                max=candies[i];
            }
        }
        int l=-1,r=max+2;
        while(l+1<r){
            int mid=l+(r-l)/2;
            if(check(mid,candies,k)){
                l=mid;
            }else{
                r=mid;
            }
        }
        return l;
    }
    public boolean check(int mid,int[]candies,long k){
        if(mid==0){
            return true;
        }
        long sum=0;
        for(int i=0;i<candies.length;i++){
            sum+=candies[i]/mid;
        }
        return sum>=k;
    }
    public int maxPointsInsideSquare(int[][] points, String s) {
        HashMap<Character, int[]> hashMap = new HashMap<>();
        int dead=Integer.MAX_VALUE;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int[] point = points[i];
            if (hashMap.containsKey(c)) {
                int max = Math.max(Math.abs(point[0]), Math.abs(point[1]));
                int curMax = Math.max(Math.abs(hashMap.get(c)[0]), Math.abs(hashMap.get(c)[1]));
                if (max < curMax) {
                    hashMap.put(c, point);
                    dead = Math.min(dead, curMax);
                } else if (max > curMax) {
                    dead = Math.min(dead, max);
                } else {
                    hashMap.remove(c);
                    dead = Math.max(dead, curMax);
                }
            } else {
                hashMap.put(c, point);
            }
        }
        int res=0;
        for (char c : hashMap.keySet()) {
            int[] point = hashMap.get(c);
            int curMax = Math.max(Math.abs(point[0]), Math.abs(point[1]));
            if (dead >curMax) {
                res++;
            }
        }
        return res;
    }
}
//1283. 使结果不超过阈值的最小除数
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数数组 nums 和一个正整数 threshold  ，你需要选择一个正整数作为除数，然后将数组里每个数都除以它，并对除法结果求和。
//
//请你找出能够使上述结果小于等于阈值 threshold 的除数中 最小 的那个。
//
//每个数除以除数后都向上取整，比方说 7/3 = 3 ， 10/2 = 5 。
//
//题目保证一定有解。
//
//
//
//示例 1：
//
//输入：nums = [1,2,5,9], threshold = 6
//输出：5
//解释：如果除数为 1 ，我们可以得到和为 17 （1+2+5+9）。
//如果除数为 4 ，我们可以得到和为 7 (1+1+2+3) 。如果除数为 5 ，和为 5 (1+1+1+2)。
//示例 2：
//
//输入：nums = [2,3,5,7,11], threshold = 11
//输出：3
//示例 3：
//
//输入：nums = [19], threshold = 5
//输出：42187. 完成旅途的最少时间
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个数组 time ，其中 time[i] 表示第 i 辆公交车完成 一趟旅途 所需要花费的时间。
//
//每辆公交车可以 连续 完成多趟旅途，也就是说，一辆公交车当前旅途完成后，可以 立马开始 下一趟旅途。每辆公交车 独立 运行，也就是说可以同时有多辆公交车在运行且互不影响。
//
//给你一个整数 totalTrips ，表示所有公交车 总共 需要完成的旅途数目。请你返回完成 至少 totalTrips 趟旅途需要花费的 最少 时间。
//
//
//
//示例 1：
//
//输入：time = [1,2,3], totalTrips = 5
//输出：3
//解释：
//- 时刻 t = 1 ，每辆公交车完成的旅途数分别为 [1,0,0] 。
//  已完成的总旅途数为 1 + 0 + 0 = 1 。
//- 时刻 t = 2 ，每辆公交车完成的旅途数分别为 [2,1,0] 。
//  已完成的总旅途数为 2 + 1 + 0 = 3 。
//- 时刻 t = 3 ，每辆公交车完成的旅途数分别为 [3,1,1] 。
//  已完成的总旅途数为 3 + 1 + 1 = 5 。
//所以总共完成至少 5 趟旅途的最少时间为 3 。1870. 准时到达的列车最小时速
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个浮点数 hour ，表示你到达办公室可用的总通勤时间。要到达办公室，你必须按给定次序乘坐 n 趟列车。另给你一个长度为 n 的整数数组 dist ，其中 dist[i] 表示第 i 趟列车的行驶距离（单位是千米）。
//
//每趟列车均只能在整点发车，所以你可能需要在两趟列车之间等待一段时间。
//
//例如，第 1 趟列车需要 1.5 小时，那你必须再等待 0.5 小时，搭乘在第 2 小时发车的第 2 趟列车。
//返回能满足你在时限前到达办公室所要求全部列车的 最小正整数 时速（单位：千米每小时），如果无法准时到达，则返回 -1 。
//
//生成的测试用例保证答案不超过 107 ，且 hour 的 小数点后最多存在两位数字 。
//
//
//
//示例 1：
//
//输入：dist = [1,3,2], hour = 6
//输出：1
//解释：速度为 1 时：
//- 第 1 趟列车运行需要 1/1 = 1 小时。
//- 由于是在整数时间到达，可以立即换乘在第 1 小时发车的列车。第 2 趟列车运行需要 3/1 = 3 小时。
//- 由于是在整数时间到达，可以立即换乘在第 4 小时发车的列车。第 3 趟列车运行需要 2/1 = 2 小时。
//- 你将会恰好在第 6 小时到达。
//示例 2：
//
//输入：dist = [1,3,2], hour = 2.7
//输出：3
//解释：速度为 3 时：
//- 第 1 趟列车运行需要 1/3 = 0.33333 小时。
//- 由于不是在整数时间到达，故需要等待至第 1 小时才能搭乘列车。第 2 趟列车运行需要 3/3 = 1 小时。
//- 由于是在整数时间到达，可以立即换乘在第 2 小时发车的列车。第 3 趟列车运行需要 2/3 = 0.66667 小时。
//- 你将会在第 2.66667 小时到达。275. H 指数 II
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 citations ，其中 citations[i] 表示研究者的第 i 篇论文被引用的次数，citations 已经按照 非降序排列 。计算并返回该研究者的 h 指数。
//
//h 指数的定义：h 代表“高引用次数”（high citations），一名科研人员的 h 指数是指他（她）的 （n 篇论文中）至少 有 h 篇论文分别被引用了至少 h 次。
//
//请你设计并实现对数时间复杂度的算法解决此问题。
//
//
//
//示例 1：
//
//输入：citations = [0,1,3,5,6]
//输出：3
//解释：给定数组表示研究者总共有 5 篇论文，每篇论文相应的被引用了 0, 1, 3, 5, 6 次。
//     由于研究者有3篇论文每篇 至少 被引用了 3 次，其余两篇论文每篇被引用 不多于 3 次，所以她的 h 指数是 3 。
//示例 2：
//
//输入：citations = [1,2,100]
//输出：22226. 每个小孩最多能分到多少糖果
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个 下标从 0 开始 的整数数组 candies 。数组中的每个元素表示大小为 candies[i] 的一堆糖果。你可以将每堆糖果分成任意数量的 子堆 ，但 无法 再将两堆合并到一起。
//
//另给你一个整数 k 。你需要将这些糖果分配给 k 个小孩，使每个小孩分到 相同 数量的糖果。每个小孩可以拿走 至多一堆 糖果，有些糖果可能会不被分配。
//
//返回每个小孩可以拿走的 最大糖果数目 。
//
//
//
//示例 1：
//
//输入：candies = [5,8,6], k = 3
//输出：5
//解释：可以将 candies[1] 分成大小分别为 5 和 3 的两堆，然后把 candies[2] 分成大小分别为 5 和 1 的两堆。现在就有五堆大小分别为 5、5、3、5 和 1 的糖果。可以把 3 堆大小为 5 的糖果分给 3 个小孩。可以证明无法让每个小孩得到超过 5 颗糖果。
//示例 2：
//
//输入：candies = [2,5], k = 11
//输出：0
//解释：总共有 11 个小孩，但只有 7 颗糖果，但如果要分配糖果的话，必须保证每个小孩至少能得到 1 颗糖果。因此，最后每个小孩都没有得到糖果，答案是 0 。3143. 正方形中的最多点数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二维数组 points 和一个字符串 s ，其中 points[i] 表示第 i 个点的坐标，s[i] 表示第 i 个点的 标签 。
//
//如果一个正方形的中心在 (0, 0) ，所有边都平行于坐标轴，且正方形内 不 存在标签相同的两个点，那么我们称这个正方形是 合法 的。
//
//请你返回 合法 正方形中可以包含的 最多 点数。
//
//注意：
//
//如果一个点位于正方形的边上或者在边以内，则认为该点位于正方形内。
//正方形的边长可以为零。
//
//
//示例 1：410. 分割数组的最大值
//困难
//相关标签
//premium lock icon
//相关企业
//给定一个非负整数数组 nums 和一个整数 k ，你需要将这个数组分成 k 个非空的连续子数组，使得这 k 个子数组各自和的最大值 最小。
//
//返回分割后最小的和的最大值。
//
//子数组 是数组中连续的部份。
//
//
//
//示例 1：
//
//输入：nums = [7,2,5,10,8], k = 2
//输出：18
//解释：
//一共有四种方法将 nums 分割为 2 个子数组。
//其中最好的方式是将其分为 [7,2,5] 和 [10,8] 。
//因为此时这两个子数组各自的和的最大值为18，在所有情况中最小。