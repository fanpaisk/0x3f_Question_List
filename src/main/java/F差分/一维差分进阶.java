package F差分;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 一维差分进阶 {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        if (intervals.length == 0){
            return new int[][]{newInterval};
        }else if (newInterval.length == 0){
            return intervals;
        }
        List<int[]> List = new ArrayList<>(Arrays.asList(intervals));
        if (intervals[intervals.length - 1][0] <= newInterval[0]) {
            List.add(newInterval);
        }else {
            for (int i = 0; i < intervals.length; i++) {
                if (intervals[i][0] > newInterval[0]) {
                    List.add(i, newInterval);
                    break;
                }
            }
        }
        int[][] arr = new int[intervals.length + 1][2];
        int[][] array = List.toArray(arr);
        return merge(array);
    }
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (p, q) -> p[0] - q[0]); // 按照左端点从小到大排序
        List<int[]> ans = new ArrayList<>();
        for (int[] p : intervals) {
            int m = ans.size();
            if (m > 0 && p[0] <= ans.get(m - 1)[1]) { // 可以合并
                ans.get(m - 1)[1] = Math.max(ans.get(m - 1)[1], p[1]); // 更新右端点最大值
            } else { // 不相交，无法合并
                ans.add(p); // 新的合并区间
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
//57. 插入区间
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个 无重叠的 ，按照区间起始端点排序的区间列表 intervals，其中 intervals[i] = [starti, endi] 表示第 i 个区间的开始和结束，并且 intervals 按照 starti 升序排列。同样给定一个区间 newInterval = [start, end] 表示另一个区间的开始和结束。
//
//在 intervals 中插入区间 newInterval，使得 intervals 依然按照 starti 升序排列，且区间之间不重叠（如果有必要的话，可以合并区间）。
//
//返回插入之后的 intervals。
//
//注意 你不需要原地修改 intervals。你可以创建一个新数组然后返回它。
//
//
//
//示例 1：
//
//输入：intervals = [[1,3],[6,9]], newInterval = [2,5]
//输出：[[1,5],[6,9]]