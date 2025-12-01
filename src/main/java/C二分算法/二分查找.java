package C二分算法;

import java.util.*;

public class 二分查找 {
    //TODO >=target的第一个数
    public int lowerBound(int[] nums, int target) {
        int l = -1, r = nums.length;
        while (l + 1 < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid;
            } else {
                r = mid;
            }
        }
        return r;
    }
    public int lowerBound(List<Integer> nums, int target) {
        int l = -1, r = nums.size();
        while (l + 1 < r) {
            int mid = l + (r - l) / 2;
            if (nums.get(mid) < target) {
                l = mid;
            } else {
                r = mid;
            }
        }
        return r;
    }

    public int lowerBound(char[] nums, int target) {
        int l = -1, r = nums.length;
        while (l + 1 < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid;
            } else {
                r = mid;
            }
        }
        return r;
    }

    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first < 0 || first > nums.length - 1 || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int endBack = lowerBound(nums, target + 1);
        return new int[]{first, endBack - 1};
    }

    public char nextGreatestLetter(char[] letters, char target) {
        int l = lowerBound(letters, target);
        if (l < 0 || l > letters.length - 1) {
            return letters[0];
        }
        return letters[lowerBound(letters, target)];
    }

    //    public int[] numSmallerByFrequency(String[] queries, String[] words) {
//
//    }
    int[]arr;
    HashMap<Integer, List<Integer>> hashMap = new HashMap<>();
    public 二分查找(int[] arr) {
        this.arr = arr;
        for (int i = 0; i < arr.length; i++) {
            List<Integer> list = hashMap.getOrDefault(arr[i], new ArrayList<>());
            list.add(i);
            hashMap.put(arr[i], list);
        }
    }
    public int query(int left, int right, int value) {
        List<Integer> lists = hashMap.getOrDefault(value, Collections.emptyList());

        int l = lowerBound(lists, left);
        if (l < 0 || l > lists.size() - 1|| lists.get(l) > right) {
            return 0;
        }
        int r = lowerBound(lists, right+1);
        return r-l;
    }
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        Map<Integer, List<Integer>> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            List<Integer> list = hashMap.getOrDefault(nums[i], new ArrayList<>());
            list.add(i);
            hashMap.put(nums[i], list);
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int key = nums[queries[i]];
            List<Integer> list = hashMap.get(key);
            if (list.size()==1){
                res.add(-1);
                continue;
            }
            int index = lowerBound(list, queries[i]);
            if (index==list.size()-1) {
                int min=Math.min(queries[i]-list.get(index - 1),list.get(0)+nums.length-queries[i]);
                res.add(min);
            }else if (index==0){
                int min=Math.min(list.get(index + 1) - queries[i],list.get(0)+nums.length-queries[i]);
                res.add(min);
            }else {
                int min = Math.min(list.get(index + 1) - queries[i], list.get(index - 1) - queries[i]);
                res.add(min);
            }
        }
        return res;
    }
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int[] ints = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ints[i] = nums1[i];
        }
        Arrays.sort(ints);
        int res = 0;
        int nub=0;
        for (int i = 0; i < nums2.length; i++) {
            int post=Math.abs(nums1[i] - nums2[i]);
            res+=post;
            int index = lowerBound(ints, nums2[i]);
            int now=0;
            if (index<0||index>nums2.length-1) {
                 now=nums2[i] - ints[nums1.length- 1];
            }else if (index==0){
                now=ints[index]-nums2[i];
            }else {
                now = Math.min(ints[index] - nums2[i], nums2[i] - ints[index - 1]);
            }
            nub=Math.max(nub,post-now);
        }
        return res-nub;
    }
    int[]persons;
    int[]times;
    int[]clone;
    public 二分查找(int[] persons, int[] times) {
        this.persons = persons;
        this.times = times;
        this.clone=persons.clone();
        for (int i = 1; i < clone.length; i++) {
            clone[i] = clone[i] + clone[i - 1];
        }
    }
    public int q(int t) {
        if (times.length == 0) {
            return 0;
        }
        int time = lowerBound(times, t);
        if (time<0||time>times.length-1) {
            if (clone[clone.length-1]>clone.length-clone[clone.length-1]) {
                return 1;
            }else if (clone[clone.length-1]<clone.length-clone[clone.length-1]){
                return 0;
            }else {
                if (persons[persons.length-1]==1) {
                    return 1;
                }else {
                    return 0;
                }
            }
        }
        if (times[time]==t){
            if (clone[time]>time+1-clone[time]) {
                return 1;
            }else if (clone[time]<time+1-clone[time]){
                return 0;
            }else {
                if (persons[time]==1) {
                    return 1;
                }else {
                    return 0;
                }
            }
        }else {
            if (clone[time-1]>time-clone[time-1]) {
                return 1;
            }else if (clone[time-1]<time-clone[time-1]){
                return 0;
            }else {
                if (persons[time-1]==1) {
                    return 1;
                }else {
                    return 0;
                }
            }
        }
    }
}
//34. 在排序数组中查找元素的第一个和最后一个位置
//        中等
//相关标签
//premium lock icon
//        相关企业
//给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
//
//如果数组中不存在目标值 target，返回 [-1, -1]。
//
//你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。
//
//
//
//示例 1：
//
//输入：nums = [5,7,7,8,8,10], target = 8
//输出：[3,4]
//示例 2：
//
//输入：nums = [5,7,7,8,8,10], target = 6
//输出：[-1,-1]
//示例 3：
//
//输入：nums = [], target = 0
//输出：[-1,-1]744. 寻找比目标字母大的最小字母
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符数组 letters，该数组按非递减顺序排序，以及一个字符 target。letters 里至少有两个不同的字符。
//
//返回 letters 中大于 target 的最小的字符。如果不存在这样的字符，则返回 letters 的第一个字符。
//
//
//
//示例 1：
//
//输入: letters = ['c', 'f', 'j']，target = 'a'
//输出: 'c'
//解释：letters 中字典上比 'a' 大的最小字符是 'c'。
//示例 2:
//
//输入: letters = ['c','f','j'], target = 'c'
//输出: 'f'
//解释：letters 中字典顺序上大于 'c' 的最小字符是 'f'。
//示例 3:
//
//输入: letters = ['x','x','y','y'], target = 'z'
//输出: 'x'
//解释：letters 中没有一个字符在字典上大于 'z'，所以我们返回 letters[0]。1170. 比较字符串最小字母出现频次
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//定义一个函数 f(s)，统计 s  中（按字典序比较）最小字母的出现频次 ，其中 s 是一个非空字符串。
//
//例如，若 s = "dcce"，那么 f(s) = 2，因为字典序最小字母是 "c"，它出现了 2 次。
//
//现在，给你两个字符串数组待查表 queries 和词汇表 words 。对于每次查询 queries[i] ，需统计 words 中满足 f(queries[i]) < f(W) 的 词的数目 ，W 表示词汇表 words 中的每个词。
//
//请你返回一个整数数组 answer 作为答案，其中每个 answer[i] 是第 i 次查询的结果。
//
//
//
//示例 1：
//
//输入：queries = ["cbd"], words = ["zaaaz"]
//输出：[1]
//解释：查询 f("cbd") = 1，而 f("zaaaz") = 3 所以 f("cbd") < f("zaaaz")。
//示例 2：
//
//输入：queries = ["bbb","cc"], words = ["a","aa","aaa","aaaa"]
//输出：[1,2]
//解释：第一个查询 f("bbb") < f("aaaa")，第二个查询 f("aaa") 和 f("aaaa") 都 > f("cc")。2080. 区间内查询数字的频率
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//请你设计一个数据结构，它能求出给定子数组内一个给定值的 频率 。
//
//子数组中一个值的 频率 指的是这个子数组中这个值的出现次数。
//
//请你实现 RangeFreqQuery 类：
//
//RangeFreqQuery(int[] arr) 用下标从 0 开始的整数数组 arr 构造一个类的实例。
//int query(int left, int right, int value) 返回子数组 arr[left...right] 中 value 的 频率 。
//一个 子数组 指的是数组中一段连续的元素。arr[left...right] 指的是 nums 中包含下标 left 和 right 在内 的中间一段连续元素。
//
//
//
//示例 1：
//
//输入：
//["RangeFreqQuery", "query", "query"]
//[[[12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]], [1, 2, 4], [0, 11, 33]]
//输出：
//[null, 1, 2]
//
//解释：
//RangeFreqQuery rangeFreqQuery = new RangeFreqQuery([12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]);
//rangeFreqQuery.query(1, 2, 4); // 返回 1 。4 在子数组 [33, 4] 中出现 1 次。
//rangeFreqQuery.query(0, 11, 33); // 返回 2 。33 在整个子数组中出现 2 次。3488. 距离最小相等元素查询
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个 环形 数组 nums 和一个数组 queries 。
//
//对于每个查询 i ，你需要找到以下内容：
//
//数组 nums 中下标 queries[i] 处的元素与 任意 其他下标 j（满足 nums[j] == nums[queries[i]]）之间的 最小 距离。如果不存在这样的下标 j，则该查询的结果为 -1 。
//返回一个数组 answer，其大小与 queries 相同，其中 answer[i] 表示查询i的结果。
//
//
//
//示例 1：
//
//输入： nums = [1,3,1,4,1,3,2], queries = [0,3,5]
//
//输出： [2,-1,3]
//
//解释：
//
//查询 0：下标 queries[0] = 0 处的元素为 nums[0] = 1 。最近的相同值下标为 2，距离为 2。
//查询 1：下标 queries[1] = 3 处的元素为 nums[3] = 4 。不存在其他包含值 4 的下标，因此结果为 -1。
//查询 2：下标 queries[2] = 5 处的元素为 nums[5] = 3 。最近的相同值下标为 1，距离为 3（沿着循环路径：5 -> 6 -> 0 -> 1）。1818. 绝对差值和
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个正整数数组 nums1 和 nums2 ，数组的长度都是 n 。
//
//数组 nums1 和 nums2 的 绝对差值和 定义为所有 |nums1[i] - nums2[i]|（0 <= i < n）的 总和（下标从 0 开始）。
//
//你可以选用 nums1 中的 任意一个 元素来替换 nums1 中的 至多 一个元素，以 最小化 绝对差值和。
//
//在替换数组 nums1 中最多一个元素 之后 ，返回最小绝对差值和。因为答案可能很大，所以需要对 109 + 7 取余 后返回。
//
//|x| 定义为：
//
//如果 x >= 0 ，值为 x ，或者
//如果 x <= 0 ，值为 -x
//
//
//示例 1：
//
//输入：nums1 = [1,7,5], nums2 = [2,3,5]
//输出：3
//解释：有两种可能的最优方案：
//- 将第二个元素替换为第一个元素：[1,7,5] => [1,1,5] ，或者
//- 将第二个元素替换为第三个元素：[1,7,5] => [1,5,5]
//两种方案的绝对差值和都是 |1-2| + (|1-3| 或者 |5-3|) + |5-5| = 3911. 在线选举
//中等
//相关标签
//premium lock icon
//相关企业
//给你两个整数数组 persons 和 times 。在选举中，第 i 张票是在时刻为 times[i] 时投给候选人 persons[i] 的。
//
//对于发生在时刻 t 的每个查询，需要找出在 t 时刻在选举中领先的候选人的编号。
//
//在 t 时刻投出的选票也将被计入我们的查询之中。在平局的情况下，最近获得投票的候选人将会获胜。
//
//实现 TopVotedCandidate 类：
//
//TopVotedCandidate(int[] persons, int[] times) 使用 persons 和 times 数组初始化对象。
//int q(int t) 根据前面描述的规则，返回在时刻 t 在选举中领先的候选人的编号。
//
//示例：
//
//输入：
//["TopVotedCandidate", "q", "q", "q", "q", "q", "q"]
//[[[0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]], [3], [12], [25], [15], [24], [8]]
//输出：
//[null, 0, 1, 1, 0, 0, 1]
//
//解释：
//TopVotedCandidate topVotedCandidate = new TopVotedCandidate([0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]);
//topVotedCandidate.q(3); // 返回 0 ，在时刻 3 ，票数分布为 [0] ，编号为 0 的候选人领先。
//topVotedCandidate.q(12); // 返回 1 ，在时刻 12 ，票数分布为 [0,1,1] ，编号为 1 的候选人领先。
//topVotedCandidate.q(25); // 返回 1 ，在时刻 25 ，票数分布为 [0,1,1,0,0,1] ，编号为 1 的候选人领先。（在平局的情况下，1 是最近获得投票的候选人）。
//topVotedCandidate.q(15); // 返回 0
//topVotedCandidate.q(24); // 返回 0
//topVotedCandidate.q(8); // 返回 1