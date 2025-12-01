package D枚举技巧;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class 枚举中间 {
    public int minimumSum(int[] nums) {
        //从右到左最小值数组
        int[] arr = new int[nums.length];
        arr[nums.length - 1] = nums[nums.length - 1];
        for (int k = nums.length-2; k >=0 ; k--) {
            arr[k]=Math.min(arr[k+1],nums[k]);
        }
        //向右枚举，维护左边最小值
        int min = arr[0];
        int res = Integer.MAX_VALUE;
        for (int j = 1; j < nums.length-1; j++) {
            if (nums[j]>min&&nums[j]>arr[j+1]) {
                res = Math.min(res, min + nums[j] + arr[j + 1]);
            }
            min=Math.min(min,nums[j]);
        }
        if (res == Integer.MAX_VALUE){
            return -1;
        }
        return res;
    }
    public int specialTriplets(int[] nums) {
        //从右到左。记录元素数
        Map<Integer, Integer> hashMap = new HashMap<>();
        for (int i = nums.length-1; i >=2 ; i--) {
            hashMap.put(nums[i],hashMap.getOrDefault(nums[i],0) + 1);
        }
        //枚举右，同时维护左元素数
        int res = 0;
        Map<Integer, Integer> hashMapLeft = new HashMap<>();
        hashMapLeft.put(nums[0],1);
        for (int j = 1; j <nums.length-1 ; j++) {
            int target=nums[j]*2;
            Integer left = hashMapLeft.getOrDefault(target, 0);
            Integer right = hashMap.getOrDefault(target, 0);
            res+=left*right;
            hashMapLeft.put(nums[j],hashMapLeft.getOrDefault(nums[j],0) + 1);
            hashMap.put(nums[j+1],hashMap.get(nums[j+1]) -1);
            if (hashMap.get(nums[j+1])==0)
            {
                hashMap.remove(nums[j+1]);
            }
        }
        return res;
    }
    public int countPalindromicSubsequence(String s) {
        boolean[] hashSetLeft = new boolean[26];
        Map<Character, Integer> hashMapRight = new HashMap<>();
        for (int k = s.length()-1; k>=2; k--) {
            hashMapRight.put(s.charAt(k),hashMapRight.getOrDefault(s.charAt(k),0) + 1);
        }
        Set<String> hashSetRes = new HashSet<>();
        hashSetLeft[s.charAt(0)-'a'] = true;
        String string = "";
        for (int j = 1; j<s.length()-1; j++) {
            for (int i=0; i<26; i++) {
                char c = (char) ('a' + i);
                if (hashSetLeft[i]&&hashMapRight.containsKey(c)) {
                    string=""+c + s.charAt(j) + c;
                    hashSetRes.add(string);
                }
            }
            hashSetLeft[s.charAt(j)-'a'] = true;
            hashMapRight.put(s.charAt(j+1),hashMapRight.get(s.charAt(j+1))-1);
            if (hashMapRight.get(s.charAt(j+1))==0){
                hashMapRight.remove(s.charAt(j+1));
            }
        }
        return hashSetRes.size();
    }
}
//2909. 元素和最小的山形三元组 II
//中等
//        相关标签
//premium lock icon
//        相关企业
//提示
//给你一个下标从 0 开始的整数数组 nums 。
//
//如果下标三元组 (i, j, k) 满足下述全部条件，则认为它是一个 山形三元组 ：
//
//i < j < k
//nums[i] < nums[j] 且 nums[k] < nums[j]
//请你找出 nums 中 元素和最小 的山形三元组，并返回其 元素和 。如果不存在满足条件的三元组，返回 -1 。
//
//
//
//示例 1：
//
//输入：nums = [8,6,1,5,3]
//输出：9
//解释：三元组 (2, 3, 4) 是一个元素和等于 9 的山形三元组，因为：
//        - 2 < 3 < 4
//        - nums[2] < nums[3] 且 nums[4] < nums[3]
//这个三元组的元素和等于 nums[2] + nums[3] + nums[4] = 9 。可以证明不存在元素和小于 9 的山形三元组。3583. 统计特殊三元组
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 nums。
//
//特殊三元组 定义为满足以下条件的下标三元组 (i, j, k)：
//
//0 <= i < j < k < n，其中 n = nums.length
//nums[i] == nums[j] * 2
//nums[k] == nums[j] * 2
//返回数组中 特殊三元组 的总数。
//
//由于答案可能非常大，请返回结果对 109 + 7 取余数后的值。
//
//
//
//示例 1：
//
//输入： nums = [6,3,6]
//
//输出： 1
//
//解释：
//
//唯一的特殊三元组是 (i, j, k) = (0, 1, 2)，其中：
//
//nums[0] = 6, nums[1] = 3, nums[2] = 6
//nums[0] = nums[1] * 2 = 3 * 2 = 6
//nums[2] = nums[1] * 2 = 3 * 2 = 61930. 长度为 3 的不同回文子序列
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s ，返回 s 中 长度为 3 的不同回文子序列 的个数。
//
//即便存在多种方法来构建相同的子序列，但相同的子序列只计数一次。
//
//回文 是正着读和反着读一样的字符串。
//
//子序列 是由原字符串删除其中部分字符（也可以不删除）且不改变剩余字符之间相对顺序形成的一个新字符串。
//
//例如，"ace" 是 "abcde" 的一个子序列。