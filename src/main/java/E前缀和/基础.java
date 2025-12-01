package E前缀和;

public class 基础 {
    public int s(int[] nums,int right,int left) {
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i + 1] = s[i] + nums[i];
        }
        return s[right + 1] - s[left];
    }
    public int subarraySum(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            int start=Math.max(0,i-nums[i]);
            res += s(nums,i+1,start);
        }
        return res;
    }
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] s = new int[words.length + 1];
        for (int i = 0; i < words.length; i++) {
            int sum = 0;
            if (helper(words[i].charAt(0))&&helper(words[i].charAt(words[i].length()-1))){
                sum=1;
            }
            s[i+1]=s[i]+sum;
        }
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            res[i] = s[end + 1] - s[start];
        }
        return res;
    }
    private boolean helper(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int[] s = new int[nums.length + 1];
        int l=0;
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i]%2==0&&nums[i+1]%2!=0)||(nums[i]%2!=0&&nums[i+1]%2==0)) {
                s[i+1]=s[i];
            }else {
                s[i+1]=i+1;
            }
        }
        boolean[] res = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            if (s[start+1]==s[end+1]) {
                res[i] = true;
            }
        }
        return res;
    }
    public int maxAbsoluteSum(int[] nums) {
        int[] s = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            s[i+1]=s[i]+nums[i];
        }
        int max = 0;
        int min = Integer.MAX_VALUE;
        int res=0;
        for (int i = 0; i < s.length; i++) {
            max = Math.max(max,s[i]);
            min = Math.min(min,s[i]);
            int abs1 = Math.abs(s[i] - max);
            int abs2 = Math.abs(s[i] - min);
            res = Math.max(res,abs2);
            res = Math.max(res,abs1);
        }
        return res;
    }
    public long shiftDistance(String s, String t, int[] nextCost, int[] previousCost) {
        long[] sNext = new long[nextCost.length + 1];
        long[] sPre = new long[previousCost.length + 1];
        long sumNext = 0;
        long sumPre = 0;
        for (int i = 0; i < nextCost.length; i++) {
            sumNext += nextCost[i];
            sumPre += previousCost[i];
            sNext[i+1] =sNext[i]+nextCost[i] ;
            sPre[i+1] =sPre[i]+previousCost[i] ;
        }
        long res = 0;
        for (int i = 0; i < s.length(); i++) {
            char sC = s.charAt(i);
            char tC = t.charAt(i);
            if (tC >= sC) {
                long zheng = sNext[tC - 'a'] - sNext[sC - 'a'];
                long ni = sumPre-(sPre[tC + 1 - 'a'] - sPre[sC + 1 - 'a']);
                res+=Math.min(zheng,ni);
            }else {
                long ni=sPre[sC + 1 - 'a'] - sPre[tC + 1 - 'a'];
                long zheng= sumNext-(sNext[sC  - 'a'] - sNext[tC - 'a']);
                res+=Math.min(zheng,ni);
            }
        }
        return res;
    }
}
//3427. 变长子数组求和
//        简单
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个长度为 n 的整数数组 nums 。对于 每个 下标 i（0 <= i < n），定义对应的子数组 nums[start ... i]（start = max(0, i - nums[i])）。
//
//返回为数组中每个下标定义的子数组中所有元素的总和。
//
//子数组 是数组中的一个连续、非空 的元素序列。
//
//
//示例 1：
//
//输入：nums = [2,3,1]
//
//输出：11
//
//解释：
//
//下标 i	子数组	和
//0	nums[0] = [2]	2
//        1	nums[0 ... 1] = [2, 3]	5
//        2	nums[1 ... 2] = [3, 1]	4
//总和	 	11
//总和为 11 。因此，输出 11 。2559. 统计范围内的元音字符串数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始的字符串数组 words 以及一个二维整数数组 queries 。
//
//每个查询 queries[i] = [li, ri] 会要求我们统计在 words 中下标在 li 到 ri 范围内（包含 这两个值）并且以元音开头和结尾的字符串的数目。
//
//返回一个整数数组，其中数组的第 i 个元素对应第 i 个查询的答案。
//
//注意：元音字母是 'a'、'e'、'i'、'o' 和 'u' 。
//
//
//
//示例 1：
//
//输入：words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
//输出：[2,3,0]
//解释：以元音开头和结尾的字符串是 "aba"、"ece"、"aa" 和 "e" 。
//查询 [0,2] 结果为 2（字符串 "aba" 和 "ece"）。
//查询 [1,4] 结果为 3（字符串 "ece"、"aa"、"e"）。
//查询 [1,1] 结果为 0 。
//返回结果 [2,3,0] 。        int moMax=nums[0];
//        int moMin=nums[0];
//        int moMinIndex=0;
//        int moMaxIndex=0;
//        for (int i = 0; i <= nums.length-1-indexDifference; i++) {
//            if (moMax<nums[i]) {
//                moMax=nums[i];
//                moMaxIndex=i;
//            }
//            if (moMin>nums[i]) {
//                moMin=nums[i];
//                moMinIndex=i;
//            }
//            int a = Math.abs(nums[i + indexDifference] - moMin);
//            int b = Math.abs(nums[i + indexDifference] - moMax);
//            if (a>=valueDifference){
//                return new int[]{moMinIndex,i+indexDifference};
//            }else if (b>=valueDifference){
//                return new int[]{moMaxIndex,i+indexDifference};
//            }
//        }
//        return new int[]{-1,-1};3361. 两个字符串的切换距离
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个长度相同的字符串 s 和 t ，以及两个整数数组 nextCost 和 previousCost 。
//
//一次操作中，你可以选择 s 中的一个下标 i ，执行以下操作 之一 ：
//
//将 s[i] 切换为字母表中的下一个字母，如果 s[i] == 'z' ，切换后得到 'a' 。操作的代价为 nextCost[j] ，其中 j 表示 s[i] 在字母表中的下标。
//将 s[i] 切换为字母表中的上一个字母，如果 s[i] == 'a' ，切换后得到 'z' 。操作的代价为 previousCost[j] ，其中 j 是 s[i] 在字母表中的下标。
//切换距离 指的是将字符串 s 变为字符串 t 的 最少 操作代价总和。
//
//请你返回从 s 到 t 的 切换距离 。
//
//
//
//示例 1：
//
//输入：s = "abab", t = "baba", nextCost = [100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0], previousCost = [1,100,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]