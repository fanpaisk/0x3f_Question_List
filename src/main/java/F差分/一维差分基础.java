package F差分;


// 性质 1：从左到右累加 d 中的元素，可以得到数组 a。
// 性质 2：如下两个操作是等价的。
// 把 a 的子数组 a[i],a[i+1],…,a[j] 都加上 x。
// 把 d[i] 增加 x，把 d[j+1] 减少 x。
//TODO 利用性质 2，我们只需要 O(1) 的时间就可以完成对 a 的子数组的操作。最后利用性质 1 从差分数组复原出数组 a。

import java.util.List;

public class 一维差分基础 {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] d = new int[1001];
        for (int i = 0; i < trips.length; i++) {
            int x = trips[i][1];
            int y = trips[i][2];
            d[x]+=trips[i][0];
            d[y]-=trips[i][0];
        }
        int res=0;
        for (int i : d) {
            res+=i;
            if (res>capacity) {
                return false;
            }
        }
        return true;
    }
    public int numberOfPoints(List<List<Integer>> nums) {
        int max=0;
        for (List<Integer> num : nums) {
            max=Math.max(max,num.get(2));
        }
        int[] diff = new int[max + 2];
        for (List<Integer> num : nums) {
            diff[num.get(1)]+=num.get(0);
            diff[num.get(2)+1]-=num.get(0);
        }
        int res=0;
        int sum=0;
        for (int i : diff) {
            sum+=i;
            if (sum>0) {
                res++;
            }
        }
        return res;
    }
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[]diff=new int[52];
        for (int i = 0; i < ranges.length; i++) {
            int start = ranges[i][0];
            int end = ranges[i][1];
            diff[start]++;
            diff[end+1]--;
        }
        int sum=0;
        for (int i = 0; i < diff.length; i++) {
            sum+=diff[i];
            if (i>=left && i<=right&&sum<=0) {
                return false;
            }
        }
        return true;
    }
    public int maximumPopulation(int[][] logs) {
        int[] diff = new int[102];
        for (int i = 0; i <logs.length ; i++) {
            int start = logs[i][0];
            int end = logs[i][1];
            diff[start-1950]++;
            diff[end+1-1950]--;
        }
        int max=0;
        int sum=0;
        int index=0;
        for (int i = 0; i < diff.length; i++) {
            sum+=diff[i];
            if (sum>max){
                max=sum;
                index=i;
            }
        }
        return index+1950;
    }
    public int countTestedDevices(int[] batteryPercentages) {
        int[] diff = new int[batteryPercentages.length + 1];
        diff[0] = batteryPercentages[0];
        for (int i = 1; i < batteryPercentages.length; i++) {
            diff[i] = batteryPercentages[i] - batteryPercentages[i - 1];
        }
        int res=0;
        int sum=0;
        for (int i = 0; i < diff.length; i++) {
            sum+=diff[i];
            if (sum>0){
                res++;
                diff[i+1]--;
            }
        }
        return res;
    }
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n+ 2];
        for (int i = 0; i < bookings.length; i++) {
            int start = bookings[i][0];
            int end = bookings[i][1];
            diff[start]+=bookings[i][2];
            diff[end+1]-=bookings[i][2];
        }
        int[] res = new int[n];
        int sum=0;
        for (int i = 1; i < diff.length; i++) {
            sum+=diff[i];
            res[i-1]=sum;
        }
        return res;
    }
    public boolean isZeroArray(int[] nums, int[][] queries) {
        int[] diff = new int[nums.length + 1];
        diff[0]=nums[0];
        for (int i = 1; i < nums.length; i++) {
            diff[i]=nums[i]-nums[i-1];
        }
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            diff[start]++;
            diff[end+1]--;
        }
        int sum=0;
        for (int i = 0; i < diff.length; i++) {
            sum+=diff[i];
            if (sum>0){
                return false;
            }
        }
        return true;
    }
}
//1094. 拼车
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//车上最初有 capacity 个空座位。车 只能 向一个方向行驶（也就是说，不允许掉头或改变方向）
//
//给定整数 capacity 和一个数组 trips ,  trips[i] = [numPassengersi, fromi, toi] 表示第 i 次旅行有 numPassengersi 乘客，接他们和放他们的位置分别是 fromi 和 toi 。这些位置是从汽车的初始位置向东的公里数。
//
//当且仅当你可以在所有给定的行程中接送所有乘客时，返回 true，否则请返回 false。2848. 与车相交的点
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始的二维整数数组 nums 表示汽车停放在数轴上的坐标。对于任意下标 i，nums[i] = [starti, endi] ，其中 starti 是第 i 辆车的起点，endi 是第 i 辆车的终点。
//
//返回数轴上被车 任意部分 覆盖的整数点的数目。
//
//
//
//示例 1：
//
//输入：nums = [[3,6],[1,5],[4,7]]
//输出：7
//解释：从 1 到 7 的所有点都至少与一辆车相交，因此答案为 7 。
//示例 2：
//
//输入：nums = [[1,3],[5,8]]
//输出：7
//解释：1、2、3、5、6、7、8 共计 7 个点满足至少与一辆车相交，因此答案为 71893. 检查是否区域内所有整数都被覆盖
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二维整数数组 ranges 和两个整数 left 和 right 。每个 ranges[i] = [starti, endi] 表示一个从 starti 到 endi 的 闭区间 。
//
//如果闭区间 [left, right] 内每个整数都被 ranges 中 至少一个 区间覆盖，那么请你返回 true ，否则返回 false 。
//
//已知区间 ranges[i] = [starti, endi] ，如果整数 x 满足 starti <= x <= endi ，那么我们称整数x 被覆盖了。
//
//
//
//示例 1：
//
//输入：ranges = [[1,2],[3,4],[5,6]], left = 2, right = 5
//输出：true
//解释：2 到 5 的每个整数都被覆盖了：
//- 2 被第一个区间覆盖。
//- 3 和 4 被第二个区间覆盖。
//- 5 被第三个区间覆盖。1893. 检查是否区域内所有整数都被覆盖
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二维整数数组 ranges 和两个整数 left 和 right 。每个 ranges[i] = [starti, endi] 表示一个从 starti 到 endi 的 闭区间 。
//
//如果闭区间 [left, right] 内每个整数都被 ranges 中 至少一个 区间覆盖，那么请你返回 true ，否则返回 false 。
//
//已知区间 ranges[i] = [starti, endi] ，如果整数 x 满足 starti <= x <= endi ，那么我们称整数x 被覆盖了。
//
//
//
//示例 1：
//
//输入：ranges = [[1,2],[3,4],[5,6]], left = 2, right = 5
//输出：true
//解释：2 到 5 的每个整数都被覆盖了：
//- 2 被第一个区间覆盖。
//- 3 和 4 被第二个区间覆盖。
//- 5 被第三个区间覆盖。1854. 人口最多的年份
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二维整数数组 logs ，其中每个 logs[i] = [birthi, deathi] 表示第 i 个人的出生和死亡年份。
//
//年份 x 的 人口 定义为这一年期间活着的人的数目。第 i 个人被计入年份 x 的人口需要满足：x 在闭区间 [birthi, deathi - 1] 内。注意，人不应当计入他们死亡当年的人口中。
//
//返回 人口最多 且 最早 的年份。2960. 统计已测试设备
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个长度为 n 、下标从 0 开始的整数数组 batteryPercentages ，表示 n 个设备的电池百分比。
//
//你的任务是按照顺序测试每个设备 i，执行以下测试操作：
//
//如果 batteryPercentages[i] 大于 0：
//增加 已测试设备的计数。
//将下标 j 在 [i + 1, n - 1] 的所有设备的电池百分比减少 1，确保它们的电池百分比 不会低于 0 ，即 batteryPercentages[j] = max(0, batteryPercentages[j] - 1)。
//移动到下一个设备。
//否则，移动到下一个设备而不执行任何测试。
//返回一个整数，表示按顺序执行测试操作后 已测试设备 的数量。1109. 航班预订统计
//中等
//相关标签
//premium lock icon
//相关企业
//这里有 n 个航班，它们分别从 1 到 n 进行编号。
//
//有一份航班预订表 bookings ，表中第 i 条预订记录 bookings[i] = [firsti, lasti, seatsi] 意味着在从 firsti 到 lasti （包含 firsti 和 lasti ）的 每个航班 上预订了 seatsi 个座位。
//
//请你返回一个长度为 n 的数组 answer，里面的元素是每个航班预定的座位总数。3355. 零数组变换 I
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给定一个长度为 n 的整数数组 nums 和一个二维数组 queries，其中 queries[i] = [li, ri]。
//
//对于每个查询 queries[i]：
//
//在 nums 的下标范围 [li, ri] 内选择一个下标 子集。
//将选中的每个下标对应的元素值减 1。
//零数组 是指所有元素都等于 0 的数组。
//
//如果在按顺序处理所有查询后，可以将 nums 转换为 零数组 ，则返回 true，否则返回 false。
//
//
//
//示例 1：
//
//输入： nums = [1,0,1], queries = [[0,2]]
//
//输出： true
//
//解释：
//
//对于 i = 0：
//选择下标子集 [0, 2] 并将这些下标处的值减 1。
//数组将变为 [0, 0, 0]，这是一个零数组。
//示例 2：
//
//输入： nums = [4,3,2,1], queries = [[1,3],[0,2]]
//
//输出： false