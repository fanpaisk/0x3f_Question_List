package E前缀和;

import java.util.HashMap;
import java.util.Map;

public class 前缀和与哈希表_枚举右维护左 {
    public int subarraySum(int[] nums, int k) {
        //前缀和
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1]=s[i]+nums[i];
        }
        int res = 0;
        //记录左边不同值前缀和的数量
        Map<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(0, 1);
        for (int i = 1; i <= nums.length; i++) {
            int target = s[i] - k;
            res+=hashMap.getOrDefault(target, 0);
            hashMap.put(s[i], hashMap.getOrDefault(s[i], 0) + 1);
        }
        return res;
    }
    public int numOfSubarrays(int[] arr) {
        int[] s = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            s[i+1]=s[i]+arr[i];
        }
        int res = 0;
        int jiCount=0;
        int ouCount=1;
        for(int i=1;i<s.length;i++){
            if (s[i]%2==0){
                res+=jiCount;
                ouCount++;
            }else {
                res+=ouCount;
                jiCount++;
            }
        }
        return res;
    }
    public int subarraysDivByK(int[] nums, int k) {
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1]=s[i]+nums[i];
        }
        Map<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(0,1);
        int res=0;
        for (int i = 1; i <s.length ; i++) {
            int curYU = s[i] % k;
            res+=hashMap.getOrDefault(curYU,0);
            if (curYU>=0) {
                res += hashMap.getOrDefault(curYU - k, 0);
            }else {
                res +=hashMap.getOrDefault(curYU+k,0);
            }
            hashMap.put(curYU,hashMap.getOrDefault(curYU,0)+1);
        }
        return res;
    }
    public boolean checkSubarraySum(int[] nums, int k) {
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1]=s[i]+nums[i];
        }
        int[] kYU = new int[k];
        kYU[0]=1;
        int res=0;
        for (int j=2; j<s.length ; j++) {
            int curYU = s[j-1] % k;
            int jYU = s[j] % k;
            res+= kYU[jYU];
            kYU[curYU]++;
        }
        return res!=0;
    }
    public int findMaxLength(int[] nums) {
        int[] s = new int[nums.length+1];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==1){
                s[i+1]=s[i]+1;
            }else {
                s[i+1]=s[i]-1;
            }
        }
        Map<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(0,0);
        int res=0;
        for (int i = 1; i < s.length; i++) {
            int target = s[i];
            if (hashMap.containsKey(target)) {
                res = Math.max(res, i-hashMap.get(target));
            }else {
                hashMap.put(target,i);
            }
        }
        return res;
    }
    public String[] findLongestSubarray(String[] array) {
        int[] s = new int[array.length+1];
        for (int i = 0; i < array.length; i++) {
            if (Character.isLetter(array[i].charAt(0))){
                s[i+1]=s[i]+1;
            }else {
                s[i+1]=s[i]-1;
            }
        }
        Map<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(0,0);
        int start=0;
        int end=0;
        int res=0;
        for (int i = 1; i < s.length; i++) {
            int target = s[i];
            if (hashMap.containsKey(target)) {
                if (res<i-hashMap.get(target)){
                    res=i-hashMap.get(target);
                    start=hashMap.get(target);
                    end=i-1;
                }
            }else {
                hashMap.put(target,i);
            }
        }
        if(start==-1&&end==-1){
            return new String[]{""};
        }
        String[] strings = new String[end - start + 1];
        int index=0;
        for (int i = start; i <=end ; i++) {
            strings[index++]=array[i];
        }
        return strings;
    }

}
//560. 和为 K 的子数组
//        尝试过
//中等
//        相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
//
//子数组是数组中元素的连续非空序列。
//
//
//
//示例 1：
//
//输入：nums = [1,1,1], k = 2
//输出：2
//示例 2：
//
//输入：nums = [1,2,3], k = 3
//输出：2
//
//
//提示：
//
//        1 <= nums.length <= 2 * 104
//        -1000 <= nums[i] <= 1000
//        -107 <= k <= 1071524. 和为奇数的子数组数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 arr 。请你返回和为 奇数 的子数组数目。
//
//由于答案可能会很大，请你将结果对 10^9 + 7 取余后返回。
//
//
//
//示例 1：
//
//输入：arr = [1,3,5]
//输出：4
//解释：所有的子数组为 [[1],[1,3],[1,3,5],[3],[3,5],[5]] 。
//所有子数组的和为 [1,4,9,3,8,5].
//奇数和包括 [1,9,3,5] ，所以答案为 4 。974. 和可被 K 整除的子数组
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个整数数组 nums 和一个整数 k ，返回其中元素之和可被 k 整除的非空 子数组 的数目。
//
//子数组 是数组中 连续 的部分。
//
//
//
//示例 1：
//
//输入：nums = [4,5,0,-2,-3,1], k = 5
//输出：7
//解释：
//有 7 个子数组满足其元素之和可被 k = 5 整除：
//[4, 5, 0, -2, -3, 1], [5], [5, 0], [5, 0, -2, -3], [0], [0, -2, -3], [-2, -3]525. 连续数组
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个二进制数组 nums , 找到含有相同数量的 0 和 1 的最长连续子数组，并返回该子数组的长度。
//
//
//
//示例 1：
//
//输入：nums = [0,1]
//输出：2
//说明：[0, 1] 是具有相同数量 0 和 1 的最长连续子数组。
//示例 2：
//
//输入：nums = [0,1,0]
//输出：2
//说明：[0, 1] (或 [1, 0]) 是具有相同数量 0 和 1 的最长连续子数组。
//示例 3：
//
//输入：nums = [0,1,1,1,1,1,0,0,0]
//输出：6
//解释：[1,1,1,0,0,0] 是具有相同数量 0 和 1 的最长连续子数组。