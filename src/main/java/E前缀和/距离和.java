package E前缀和;

public class 距离和 {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1]=s[i]+nums[i];
        }
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i]= (s[nums.length]-s[i+1]) - (nums[i]*(nums.length-i-1)) + ((nums[i]*i) - s[i]);
        }
        return res;
    }
//    public long[] distance(int[] nums) {

//    }
}
//1685. 有序数组中差绝对值之和
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个 非递减 有序整数数组 nums 。
//
//请你建立并返回一个整数数组 result，它跟 nums 长度相同，且result[i] 等于 nums[i] 与数组中所有其他元素差的绝对值之和。
//
//换句话说， result[i] 等于 sum(|nums[i]-nums[j]|) ，其中 0 <= j < nums.length 且 j != i （下标从 0 开始）。
//
//
//
//示例 1：
//
//输入：nums = [2,3,5]
//输出：[4,3,5]
//解释：假设数组下标从 0 开始，那么
//result[0] = |2-2| + |2-3| + |2-5| = 0 + 1 + 3 = 4，
//result[1] = |3-2| + |3-3| + |3-5| = 1 + 0 + 2 = 3，
//result[2] = |5-2| + |5-3| + |5-5| = 3 + 2 + 0 = 5。2615. 等值距离和
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始的整数数组 nums 。现有一个长度等于 nums.length 的数组 arr 。对于满足 nums[j] == nums[i] 且 j != i 的所有 j ，arr[i] 等于所有 |i - j| 之和。如果不存在这样的 j ，则令 arr[i] 等于 0 。
//
//返回数组 arr 。