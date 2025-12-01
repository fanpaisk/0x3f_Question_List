package B双指针;

import java.util.Arrays;
import java.util.Collections;

public class 分组循环 {
    /*
///   核心思想：
//    外层循环负责遍历组之前的准备工作（记录开始位置），和遍历组之后的统计工作（更新答案最大值）。
//    内层循环负责遍历组，找出这一组最远在哪结束。
//    这个写法的好处是，各个逻辑块分工明确，也不需要特判最后一组（易错点）。以我的经验，这个写法是所有写法中最不容易出 bug 的，推荐这种写法。
     */
    public int maxPower(String s) {
        char[] nums = s.toCharArray();
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
                l++;
            }
            res = Math.max(res, l - temp + 1);
            l++;
        }
        return res;
    }

    public boolean checkZeroOnes(String s) {
        char[] nums = s.toCharArray();
        int l = 0;
        int res0 = 0;
        int res1 = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
                l++;
            }
            if (nums[l] == '0') {
                res0 = Math.max(res0, l - temp + 1);
            } else if (nums[l] == '1') {
                res1 = Math.max(res1, l - temp + 1);
            }
            l++;
        }
        return res1 > res0;
    }

    public int longestContinuousSubstring(String s) {
        char[] nums = s.toCharArray();
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] + 1 == nums[l + 1]) {
                l++;
            }
            res = Math.max(res, l - temp + 1);
            l++;
        }
        return res;
    }

    public boolean hasSpecialSubstring(String s, int k) {
        char[] nums = s.toCharArray();
        int l = 0;
        boolean res = false;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
                l++;
            }
            if (l - temp + 1 == k) {
                res = true;
                break;
            }
            l++;
        }
        return res;
    }

    public int findLengthOfLCIS(int[] nums) {
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] < nums[l + 1]) {
                l++;
            }
            res = Math.max(res, l - temp + 1);
            l++;
        }
        return res;
    }

    public int countBinarySubstrings(String s) {
        char[] nums = s.toCharArray();
        int l = 0;
        int res = 0;
        while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
            l++;
        }
        int r = l + 1;
        int tempL = 0;
        int tempR = l + 1;
        while (r < nums.length) {
            while (r < nums.length - 1 && nums[r] == nums[r + 1]) {
                r++;
            }
            int n = Math.min(r - tempR + 1, l - tempL + 1);
            res += n * (n + 1) / 2;
            tempL = tempR;
            l = r;
            r = l + 1;
            tempR = l + 1;
        }
        return res;
    }

    public int maxTurbulenceSize(int[] nums) {
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            if (l < nums.length - 2 &&nums[l] < nums[l + 1] && nums[l+1] > nums[l + 2]) {
                while (l < nums.length - 2 && nums[l] < nums[l + 1] && nums[l + 1] > nums[l + 2]) {
                    l += 2;
                }
                while (l < nums.length - 1 && nums[l] < nums[l + 1]) {
                    l++;
                }
            }else if (l < nums.length - 2 &&nums[l] > nums[l + 1] && nums[l] < nums[l + 2]) {
                while (l < nums.length - 2 && nums[l] > nums[l + 1] && nums[l] < nums[l + 2]) {
                    l += 2;
                }
                while (l < nums.length - 1 && nums[l] > nums[l + 1]) {
                    l++;
                }
            }
            res = Math.max(res, l - temp + 1);
            l++;
        }
        return res;
    }
    public long getDescentPeriods(int[] nums) {
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] > nums[l + 1]) {
                l++;
            }
            int n=l-temp+1;
            res+=n*(n+1)/2 ;
            l++;
        }
        return res;
    }
    public int reductionOperations(int[] arr) {
        int[] nums = Arrays.stream(arr)
                .boxed()
                .sorted(Collections.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] > nums[l + 1]) {
                l++;
            }
            if (nums[nums.length-1]!= nums[l]) {
                res += l + 1;
            }
            l++;
        }
        return res;
    }
    public int longestMountain(int[] nums) {
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            boolean up = false;
            boolean down = false;
            if (l < nums.length - 1 && nums[l] < nums[l + 1]) {
                while (l < nums.length - 1 && nums[l] < nums[l + 1]) {
                    up = true;
                    l++;
                }
                while (l < nums.length - 1 && nums[l] > nums[l + 1]) {
                    down = true;
                    l++;
                }
                if (up && down) {
                    res = Math.max(res, l - temp + 1);
                }
            }else {
                l++;
            }
        }
        return res;
    }
    public boolean winnerOfGame(String colors) {
        char[] nums = colors.toCharArray();
        int l = 0;
        int resA = 0;
        int resB = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
                l++;
            }
            if (nums[l]=='A') {
                resA+=l-temp-1;
            }else if (nums[l]=='B') {
                resB+=l-temp-1;
            }
            l++;
        }
        return resA>resB;
    }
    public int countHomogenous(String s) {
        char[] charArray = s.toCharArray();
        int l = 0;
        long res = 0;
        while (l<charArray.length){
            int temp = l;
            while (l<charArray.length-1&&charArray[l]==charArray[l+1]){
                l++;
            }
            long n=l-temp+1;
            res+=n*(n+1)/2;
            l++;
        }
        return (int)(res%1000000007);
    }
    public int minCost(String colors, int[] neededTime) {
        char[] nums = colors.toCharArray();
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            while (l < nums.length - 1 && nums[l] == nums[l + 1]) {
                l++;
            }
            if (l-temp+1>1){
                int max=0;
                for (int i = temp; i <=l ; i++) {
                    res += neededTime[i];
                    if (max<neededTime[i]){
                        max=neededTime[i];
                    }
                }
                res-=max;
            }
            l++;
        }
        return res;
    }
    public int longestBeautifulSubstring(String word) {
        char[] nums = word.toCharArray();
        int l = 0;
        int res = 0;
        while (l < nums.length) {
            int temp = l;
            int count = 1;
            while (l < nums.length - 1 && (nums[l] == nums[l + 1]
                    ||nums[l]<nums[l + 1]
            )) {
                if (nums[l]!=nums[l + 1]) {
                    count++;
                }
                l++;
            }
            if (count==5) {
                res = Math.max(res, l - temp + 1);
            }
            l++;
        }
        return res;
    }
}
//1446. 连续字符
//        简单
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个字符串 s ，字符串的「能量」定义为：只包含一种字符的最长非空子字符串的长度。
//
//请你返回字符串 s 的 能量。
//
//
//
//示例 1：
//
//输入：s = "leetcode"
//输出：2
//解释：子字符串 "ee" 长度为 2 ，只包含字符 'e' 。1869. 哪种连续子字符串更长
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个二进制字符串 s 。如果字符串中由 1 组成的 最长 连续子字符串 严格长于 由 0 组成的 最长 连续子字符串，返回 true ；否则，返回 false 。
//
//例如，s = "110100010" 中，由 1 组成的最长连续子字符串的长度是 2 ，由 0 组成的最长连续子字符串的长度是 3 。
//注意，如果字符串中不存在 0 ，此时认为由 0 组成的最长连续子字符串的长度是 0 。字符串中不存在 1 的情况也适用此规则。
//
//
//
//示例 1：
//
//输入：s = "1101"
//输出：true
//解释：
//由 1 组成的最长连续子字符串的长度是 2："1101"
//由 0 组成的最长连续子字符串的长度是 1："1101"
//由 1 组成的子字符串更长，故返回 true 。
//示例 2：
//
//输入：s = "111000"
//输出：false
//解释：
//由 1 组成的最长连续子字符串的长度是 3："111000"
//由 0 组成的最长连续子字符串的长度是 3："111000"
//由 1 组成的子字符串不比由 0 组成的子字符串长，故返回 false 。2414. 最长的字母序连续子字符串的长度
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//字母序连续字符串 是由字母表中连续字母组成的字符串。换句话说，字符串 "abcdefghijklmnopqrstuvwxyz" 的任意子字符串都是 字母序连续字符串 。
//
//例如，"abc" 是一个字母序连续字符串，而 "acb" 和 "za" 不是。
//给你一个仅由小写英文字母组成的字符串 s ，返回其 最长 的 字母序连续子字符串 的长度。
//
//
//
//示例 1：
//
//输入：s = "abacaba"
//输出：2
//解释：共有 4 个不同的字母序连续子字符串 "a"、"b"、"c" 和 "ab" 。
//"ab" 是最长的字母序连续子字符串。3456. 找出长度为 K 的特殊子字符串
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s 和一个整数 k。
//
//判断是否存在一个长度 恰好 为 k 的子字符串，该子字符串需要满足以下条件：
//
//该子字符串 只包含一个唯一字符（例如，"aaa" 或 "bbb"）。
//如果该子字符串的 前面 有字符，则该字符必须与子字符串中的字符不同。
//如果该子字符串的 后面 有字符，则该字符也必须与子字符串中的字符不同。
//如果存在这样的子串，返回 true；否则，返回 false。
//
//子字符串 是字符串中的连续、非空字符序列。
//
//
//
//示例 1：
//
//输入： s = "aaabaaa", k = 3
//
//输出： true
//
//解释：
//
//子字符串 s[4..6] == "aaa" 满足条件：
//
//长度为 3。
//所有字符相同。
//子串 "aaa" 前的字符是 'b'，与 'a' 不同。
//子串 "aaa" 后没有字符。674. 最长连续递增序列
//简单
//相关标签
//premium lock icon
//相关企业
//给定一个未经排序的整数数组，找到最长且 连续递增的子序列，并返回该序列的长度。
//
//连续递增的子序列 可以由两个下标 l 和 r（l < r）确定，如果对于每个 l <= i < r，都有 nums[i] < nums[i + 1] ，那么子序列 [nums[l], nums[l + 1], ..., nums[r - 1], nums[r]] 就是连续递增子序列。
//
//
//
//示例 1：
//
//输入：nums = [1,3,5,4,7]
//输出：3
//解释：最长连续递增序列是 [1,3,5], 长度为3。
//尽管 [1,3,5,7] 也是升序的子序列, 但它不是连续的，因为 5 和 7 在原数组里被 4 隔开。
//示例 2：
//
//输入：nums = [2,2,2,2,2]
//输出：1
//解释：最长连续递增序列是 [2], 长度为1。696. 计数二进制子串
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给定一个字符串 s，统计并返回具有相同数量 0 和 1 的非空（连续）子字符串的数量，并且这些子字符串中的所有 0 和所有 1 都是成组连续的。
//
//重复出现（不同位置）的子串也要统计它们出现的次数。
//
//
//示例 1：
//
//输入：s = "00110011"
//输出：6
//解释：6 个子串满足具有相同数量的连续 1 和 0 ："0011"、"01"、"1100"、"10"、"0011" 和 "01" 。
//注意，一些重复出现的子串（不同位置）要统计它们出现的次数。
//另外，"00110011" 不是有效的子串，因为所有的 0（还有 1 ）没有组合在一起。
//示例 2：
//
//输入：s = "10101"
//输出：4
//解释：有 4 个子串："10"、"01"、"10"、"01" ，具有相同数量的连续 1 和 0 。978. 最长湍流子数组
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个整数数组 arr ，返回 arr 的 最大湍流子数组的长度 。
//
//如果比较符号在子数组中的每个相邻元素对之间翻转，则该子数组是 湍流子数组 。
//
//更正式地来说，当 arr 的子数组 A[i], A[i+1], ..., A[j] 满足仅满足下列条件时，我们称其为湍流子数组：
//
//若 i <= k < j ：
//当 k 为奇数时， A[k] > A[k+1]，且
//当 k 为偶数时，A[k] < A[k+1]；
//或 若 i <= k < j ：
//当 k 为偶数时，A[k] > A[k+1] ，且
//当 k 为奇数时， A[k] < A[k+1]。
//
//
//示例 1：
//
//输入：arr = [9,4,2,10,7,8,8,1,9]
//输出：5
//解释：arr[1] > arr[2] < arr[3] > arr[4] < arr[5]2110. 股票平滑下跌阶段的数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 prices ，表示一支股票的历史每日股价，其中 prices[i] 是这支股票第 i 天的价格。
//
//一个 平滑下降的阶段 定义为：对于 连续一天或者多天 ，每日股价都比 前一日股价恰好少 1 ，这个阶段第一天的股价没有限制。
//
//请你返回 平滑下降阶段 的数目。1887. 使数组元素相等的减少操作次数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 nums ，你的目标是令 nums 中的所有元素相等。完成一次减少操作需要遵照下面的几个步骤：
//
//找出 nums 中的 最大 值。记这个值为 largest 并取其下标 i （下标从 0 开始计数）。如果有多个元素都是最大值，则取最小的 i 。
//找出 nums 中的 下一个最大 值，这个值 严格小于 largest ，记为 nextLargest 。
//将 nums[i] 减少到 nextLargest 。
//返回使 nums 中的所有元素相等的操作次数。
//
//
//
//示例 1：
//
//输入：nums = [5,1,3]
//输出：3
//解释：需要 3 次操作使 nums 中的所有元素相等：
//1. largest = 5 下标为 0 。nextLargest = 3 。将 nums[0] 减少到 3 。nums = [3,1,3] 。
//2. largest = 3 下标为 0 。nextLargest = 1 。将 nums[0] 减少到 1 。nums = [1,1,3] 。
//3. largest = 3 下标为 2 。nextLargest = 1 。将 nums[2] 减少到 1 。nums = [1,1,1] 845. 数组中的最长山脉
//中等
//相关标签
//premium lock icon
//相关企业
//把符合下列属性的数组 arr 称为 山脉数组 ：
//
//arr.length >= 3
//存在下标 i（0 < i < arr.length - 1），满足
//arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
//arr[i] > arr[i + 1] > ... > arr[arr.length - 1]
//给出一个整数数组 arr，返回最长山脉子数组的长度。如果不存在山脉子数组，返回 0 。。2038. 如果相邻两个颜色均相同则删除当前颜色
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//总共有 n 个颜色片段排成一列，每个颜色片段要么是 'A' 要么是 'B' 。给你一个长度为 n 的字符串 colors ，其中 colors[i] 表示第 i 个颜色片段的颜色。
//
//Alice 和 Bob 在玩一个游戏，他们 轮流 从这个字符串中删除颜色。Alice 先手 。
//
//如果一个颜色片段为 'A' 且 相邻两个颜色 都是颜色 'A' ，那么 Alice 可以删除该颜色片段。Alice 不可以 删除任何颜色 'B' 片段。
//如果一个颜色片段为 'B' 且 相邻两个颜色 都是颜色 'B' ，那么 Bob 可以删除该颜色片段。Bob 不可以 删除任何颜色 'A' 片段。
//Alice 和 Bob 不能 从字符串两端删除颜色片段。
//如果其中一人无法继续操作，则该玩家 输 掉游戏且另一玩家 获胜 。
//假设 Alice 和 Bob 都采用最优策略，如果 Alice 获胜，请返回 true，否则 Bob 获胜，返回 false。1759. 统计同质子字符串的数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s ，返回 s 中 同质子字符串 的数目。由于答案可能很大，只需返回对 109 + 7 取余 后的结果。
//
//同质字符串 的定义为：如果一个字符串中的所有字符都相同，那么该字符串就是同质字符串。
//
//子字符串 是字符串中的一个连续字符序列。
//
//
//
//示例 1：
//
//输入：s = "abbcccaa"
//输出：13
//解释：同质子字符串如下所列：
//"a"   出现 3 次。
//"aa"  出现 1 次。
//"b"   出现 2 次。
//"bb"  出现 1 次。
//"c"   出现 3 次。
//"cc"  出现 2 次。
//"ccc" 出现 1 次。
//3 + 1 + 2 + 1 + 3 + 2 + 1 = 131578. 使绳子变成彩色的最短时间
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//Alice 把 n 个气球排列在一根绳子上。给你一个下标从 0 开始的字符串 colors ，其中 colors[i] 是第 i 个气球的颜色。
//
//Alice 想要把绳子装扮成 五颜六色的 ，且她不希望两个连续的气球涂着相同的颜色，所以她喊来 Bob 帮忙。Bob 可以从绳子上移除一些气球使绳子变成 彩色 。给你一个 下标从 0 开始 的整数数组 neededTime ，其中 neededTime[i] 是 Bob 从绳子上移除第 i 个气球需要的时间（以秒为单位）。
//
//返回 Bob 使绳子变成 彩色 需要的 最少时间 。
//
//
//
//示例 1：
//
//
//输入：colors = "abaac", neededTime = [1,2,3,4,5]
//输出：3
//解释：在上图中，'a' 是蓝色，'b' 是红色且 'c' 是绿色。
//Bob 可以移除下标 2 的蓝色气球。这将花费 3 秒。
//移除后，不存在两个连续的气球涂着相同的颜色。总时间 = 3 。1839. 所有元音按顺序排布的最长子字符串
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//当一个字符串满足如下条件时，我们称它是 美丽的 ：
//
//所有 5 个英文元音字母（'a' ，'e' ，'i' ，'o' ，'u'）都必须 至少 出现一次。
//这些元音字母的顺序都必须按照 字典序 升序排布（也就是说所有的 'a' 都在 'e' 前面，所有的 'e' 都在 'i' 前面，以此类推）
//比方说，字符串 "aeiou" 和 "aaaaaaeiiiioou" 都是 美丽的 ，但是 "uaeio" ，"aeoiu" 和 "aaaeeeooo" 不是美丽的 。
//
//给你一个只包含英文元音字母的字符串 word ，请你返回 word 中 最长美丽子字符串的长度 。如果不存在这样的子字符串，请返回 0 。
//
//子字符串 是字符串中一个连续的字符序列。
//
//
//
//示例 1：
//
//输入：word = "aeiaaioaaaaeiiiiouuuooaauuaeiu"
//输出：13
//解释：最长子字符串是 "aaaaeiiiiouuu" ，长度为 13 。
