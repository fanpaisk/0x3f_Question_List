package B双指针;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 单序列双指针相向双指针 {
    public String reverseVowels(String s) {
        int l = 0, r = s.length() - 1;
        char[] charArray = s.toCharArray();
        while (l < r) {
            while (l < s.length() - 1 && !isOri(charArray[l])) {
                l++;
            }
            while (r > 0 && !isOri(charArray[r])) {
                r--;
            }
            if (l >= r) {
                break;
            }
            char temp = charArray[l];
            charArray[l] = charArray[r];
            charArray[r] = temp;
            l++;
            r--;
        }
        return new String(charArray);
    }

    public boolean isOri(char a) {
        return a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u' ||
                a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U';
    }

    public boolean isPalindrome(String s) {

        int l = 0, r = s.length() - 1;
        char[] charArray = s.toCharArray();
        while (l < r) {
            while (l < s.length() - 1 && !Character.isLetterOrDigit(charArray[l])) {
                l++;
            }
            while (r > 0 && !Character.isLetterOrDigit(charArray[r])) {
                r--;
            }
            if (l >= r) {
                return true;
            }
            char leftChar = Character.toLowerCase(charArray[l]);
            char rightChar = Character.toLowerCase(charArray[r]);
            if (leftChar != rightChar) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public int minimumLength(String s) {
        char[] charArray = s.toCharArray();
        int l = 0, r = s.length() - 1;
        while (l < r && charArray[l] == charArray[r]) {
            char c = charArray[l];
            while (l <= r && charArray[l] == c) {
                l++;
            }
            while (l <= r && charArray[r] == c) {
                r--;
            }
        }
        return r - l + 1;
    }

    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int l = 0, r = plants.length - 1;
        int waterA = capacityA, waterB = capacityB;
        int res = 0;
        while (l < r) {
            if (waterA >= plants[l]) {
                waterA -= plants[l];
            } else {
                res++;
                waterA = capacityA;
                waterA -= plants[l];
            }
            if (waterB >= plants[l]) {
                waterB -= plants[l];
            } else {
                res++;
                waterB = capacityB;
                waterB -= plants[l];
            }
            l++;
            r--;
        }
        if (l == r) {
            int water = Math.max(waterA, waterB);
            if (water < plants[l]) {
                res++;
            }
        }
        return res;
    }

    //    public int[] sortedSquares(int[] nums) {
//
//    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l = 0, r = arr.length - 1;
        while (r - l + 1 > k) {
            if (Math.abs(arr[l] - x) <= Math.abs(arr[r] - x)) {
                r--;
            } else {
                l++;
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = l; i <= r; i++) {
            res.add(arr[i]);
        }
        return res;
    }

    public int[] getStrongest(int[] arr, int k) {
        int l = 0, r = arr.length - 1;
        Arrays.sort(arr);
        int mid = arr[(arr.length - 1) / 2];
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            if (Math.abs(arr[l] - mid) <= Math.abs(arr[r] - mid)) {
                res[i] = arr[r];
                r--;
            } else {
                res[i] = arr[l];
                l++;
            }
        }
        return res;
    }

    public boolean judgeSquareSum(int c) {
        int l = 0, r = (int) Math.sqrt(c);
        while (l <= r) {
            if (c - r * r == l * l) {
                return true;
            } else if (r * r > c - l * l) {
                r--;
            } else {
                l++;
            }
        }
        return false;
    }

    public int[] twoSum(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        while (true) {
            if (numbers[l] + numbers[r] == target) {
                return new int[]{l + 1, r + 1};
            } else if (numbers[l] + numbers[r] < target) {
                l++;
            } else {
                r--;
            }
        }
    }

    public long countFairPairs(int[] nums, int lower, int upper) {
        int l = 0, r = nums.length - 1, t = nums.length - 1;
        Arrays.sort(nums);
        long res = 0;
        while (l<t) {
            while (l<=r&&nums[l] + nums[r] >= lower) {
                r--;
            }
            while (nums[l] + nums[t] > upper) {
                t--;
            }
            if (l <= r) {
                res += t - r;
            } else {
                res += t - l;
            }
            l++;
        }
        return res;
    }
    public int findUnsortedSubarray(int[] nums) {
        int[] arr = new int[nums.length];
        int index = 0;
        for (int num : nums) {
            arr[index++] = num;
        }
        Arrays.sort(arr);
        int left = 0, right = arr.length - 1;
        while (left<right&&nums[left]==arr[left]) {
            left++;
        }
        while (left<right&&nums[right]==arr[right]) {
            right--;
        }
        if (right==left) {
            return 0;
        }
        return right - left + 1;
    }
}
//345. 反转字符串中的元音字母
//        简单
//相关标签
//premium lock icon
//        相关企业
//给你一个字符串 s ，仅反转字符串中的所有元音字母，并返回结果字符串。
//
//元音字母包括 'a'、'e'、'i'、'o'、'u'，且可能以大小写两种形式出现不止一次。
//
//
//
//示例 1：
//
//输入：s = "IceCreAm"
//
//输出："AceCreIm"
//
//解释：
//
//s 中的元音是 ['I', 'e', 'e', 'A']。反转这些元音，s 变为 "AceCreIm".
//
//示例 2：
//
//输入：s = "leetcode"
//
//输出："leotcede"

//125. 验证回文串
//        简单
//相关标签
//premium lock icon
//        相关企业
//如果在将所有大写字符转换为小写字符、并移除所有非字母数字字符之后，短语正着读和反着读都一样。则可以认为该短语是一个 回文串 。
//
//字母和数字都属于字母数字字符。
//
//给你一个字符串 s，如果它是 回文串 ，返回 true ；否则，返回 false 。
//
//
//
//示例 1：
//
//输入: s = "A man, a plan, a canal: Panama"
//输出：true
//解释："amanaplanacanalpanama" 是回文串。
//示例 2：
//
//输入：s = "race a car"
//输出：false
//解释："raceacar" 不是回文串。
//1750. 删除字符串两端相同字符后的最短长度
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个只包含字符 'a'，'b' 和 'c' 的字符串 s ，你可以执行下面这个操作（5 个步骤）任意次：
//
//选择字符串 s 一个 非空 的前缀，这个前缀的所有字符都相同。
//选择字符串 s 一个 非空 的后缀，这个后缀的所有字符都相同。
//前缀和后缀在字符串中任意位置都不能有交集。
//前缀和后缀包含的所有字符都要相同。
//同时删除前缀和后缀。
//请你返回对字符串 s 执行上面操作任意次以后（可能 0 次），能得到的 最短长度 。
//
//
//
//示例 1：
//
//输入：s = "ca"
//输出：2
//解释：你没法删除任何一个字符，所以字符串长度仍然保持不变。
//示例 2：
//
//输入：s = "cabaabac"
//输出：0
//解释：最优操作序列为：
//        - 选择前缀 "c" 和后缀 "c" 并删除它们，得到 s = "abaaba" 。
//        - 选择前缀 "a" 和后缀 "a" 并删除它们，得到 s = "baab" 。
//        - 选择前缀 "b" 和后缀 "b" 并删除它们，得到 s = "aa" 。
//        - 选择前缀 "a" 和后缀 "a" 并删除它们，得到 s = "" 。
//        2105. 给植物浇水 II
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//Alice 和 Bob 打算给花园里的 n 株植物浇水。植物排成一行，从左到右进行标记，编号从 0 到 n - 1 。其中，第 i 株植物的位置是 x = i 。
//
//每一株植物都需要浇特定量的水。Alice 和 Bob 每人有一个水罐，最初是满的 。他们按下面描述的方式完成浇水：
//
// Alice 按 从左到右 的顺序给植物浇水，从植物 0 开始。Bob 按 从右到左 的顺序给植物浇水，从植物 n - 1 开始。他们 同时 给植物浇水。
//无论需要多少水，为每株植物浇水所需的时间都是相同的。
//如果 Alice/Bob 水罐中的水足以 完全 灌溉植物，他们 必须 给植物浇水。否则，他们 首先（立即）重新装满罐子，然后给植物浇水。
//如果 Alice 和 Bob 到达同一株植物，那么当前水罐中水 更多 的人会给这株植物浇水。如果他俩水量相同，那么 Alice 会给这株植物浇水。
//给你一个下标从 0 开始的整数数组 plants ，数组由 n 个整数组成。其中，plants[i] 为第 i 株植物需要的水量。另有两个整数 capacityA 和 capacityB 分别表示 Alice 和 Bob 水罐的容量。返回两人浇灌所有植物过程中重新灌满水罐的 次数 。
//
//
//
//示例 1：
//
//输入：plants = [2,2,3,3], capacityA = 5, capacityB = 5
//输出：1
//解释：
//- 最初，Alice 和 Bob 的水罐中各有 5 单元水。
//- Alice 给植物 0 浇水，Bob 给植物 3 浇水。
//- Alice 和 Bob 现在分别剩下 3 单元和 2 单元水。
//- Alice 有足够的水给植物 1 ，所以她直接浇水。Bob 的水不够给植物 2 ，所以他先重新装满水，再浇水。
//所以，两人浇灌所有植物过程中重新灌满水罐的次数 = 0 + 0 + 1 + 0 = 1 。977. 有序数组的平方
//简单
//相关标签
//premium lock icon
//相关企业
//给你一个按 非递减顺序 排序的整数数组 nums，返回 每个数字的平方 组成的新数组，要求也按 非递减顺序 排序。
//
//
//
//示例 1：
//
//输入：nums = [-4,-1,0,3,10]
//输出：[0,1,9,16,100]
//解释：平方后，数组变为 [16,1,0,9,100]
//排序后，数组变为 [0,1,9,16,100]
//示例 2：
//
//输入：nums = [-7,-3,2,3,11]
//输出：[4,9,9,49,121]
//
//
//提示：
//
//1 <= nums.length <= 104
//-104 <= nums[i] <= 104
//nums 已按 非递减顺序 排序658. 找到 K 个最接近的元素
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个 排序好 的数组 arr ，两个整数 k 和 x ，从数组中找到最靠近 x（两数之差最小）的 k 个数。返回的结果必须要是按升序排好的。
//
//整数 a 比整数 b 更接近 x 需要满足：
//
//|a - x| < |b - x| 或者
//|a - x| == |b - x| 且 a < b
//
//
//示例 1：
//
//输入：arr = [1,2,3,4,5], k = 4, x = 3
//输出：[1,2,3,4]
//示例 2：
//
//输入：arr = [1,1,2,3,4,5], k = 4, x = -1
//输出：[1,1,2,3]1471. 数组中的 k 个最强值
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 arr 和一个整数 k 。
//
//设 m 为数组的中位数，只要满足下述两个前提之一，就可以判定 arr[i] 的值比 arr[j] 的值更强：
//
// |arr[i] - m| > |arr[j] - m|
// |arr[i] - m| == |arr[j] - m|，且 arr[i] > arr[j]
//请返回由数组中最强的 k 个值组成的列表。答案可以以 任意顺序 返回。
//
//中位数 是一个有序整数列表中处于中间位置的值。形式上，如果列表的长度为 n ，那么中位数就是该有序列表（下标从 0 开始）中位于 ((n - 1) / 2) 的元素。
//
//例如 arr = [6, -3, 7, 2, 11]，n = 5：数组排序后得到 arr = [-3, 2, 6, 7, 11] ，数组的中间位置为 m = ((5 - 1) / 2) = 2 ，中位数 arr[m] 的值为 6 。
//例如 arr = [-7, 22, 17, 3]，n = 4：数组排序后得到 arr = [-7, 3, 17, 22] ，数组的中间位置为 m = ((4 - 1) / 2) = 1 ，中位数 arr[m] 的值为 3 。
//633. 平方数之和
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个非负整数 c ，你要判断是否存在两个整数 a 和 b，使得 a2 + b2 = c 。
//
//
//
//示例 1：
//
//输入：c = 5
//输出：true
//解释：1 * 1 + 2 * 2 = 5
//示例 2：
//
//输入：c = 3
//输出：false167. 两数之和 II - 输入有序数组
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个下标从 1 开始的整数数组 numbers ，该数组已按 非递减顺序排列  ，请你从数组中找出满足相加之和等于目标数 target 的两个数。如果设这两个数分别是 numbers[index1] 和 numbers[index2] ，则 1 <= index1 < index2 <= numbers.length 。
//
//以长度为 2 的整数数组 [index1, index2] 的形式返回这两个整数的下标 index1 和 index2。
//
//你可以假设每个输入 只对应唯一的答案 ，而且你 不可以 重复使用相同的元素。
//
//你所设计的解决方案必须只使用常量级的额外空间。
//
//
//示例 1：
//
//输入：numbers = [2,7,11,15], target = 9
//输出：[1,2]
//解释：2 与 7 之和等于目标数 9 。因此 index1 = 1, index2 = 2 。返回 [1, 2] 。
//示例 2：
//
//输入：numbers = [2,3,4], target = 6
//输出：[1,3]
//解释：2 与 4 之和等于目标数 6 。因此 index1 = 1, index2 = 3 。返回 [1, 3] 。
//示例 3：
//
//输入：numbers = [-1,0], target = -1
//输出：[1,2]
//解释：-1 与 0 之和等于目标数 -1 。因此 index1 = 1, index2 = 2 。返回 [1, 2] 。2563. 统计公平数对的数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始、长度为 n 的整数数组 nums ，和两个整数 lower 和 upper ，返回 公平数对的数目 。
//
//如果 (i, j) 数对满足以下情况，则认为它是一个 公平数对 ：
//
//0 <= i < j < n，且
//lower <= nums[i] + nums[j] <= upper
//
//
//示例 1：
//
//输入：nums = [0,1,7,4,4,5], lower = 3, upper = 6
//输出：6
//解释：共计 6 个公平数对：(0,3)、(0,4)、(0,5)、(1,3)、(1,4) 和 (1,5) 。
//示例 2：
//
//输入：nums = [1,7,9,2,5], lower = 11, upper = 11
//输出：1
//解释：只有单个公平数对：(2,3) 。581. 最短无序连续子数组
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个整数数组 nums ，你需要找出一个 连续子数组 ，如果对这个子数组进行升序排序，那么整个数组都会变为升序排序。
//
//请你找出符合题意的 最短 子数组，并输出它的长度。
//
//
//
//示例 1：
//
//输入：nums = [2,6,4,8,10,9,15]
//输出：5
//解释：你只需要对 [6, 4, 8, 10, 9] 进行升序排序，那么整个表都会变为升序排序。
//示例 2：
//
//输入：nums = [1,2,3,4]
//输出：0
//示例 3：
//
//输入：nums = [1]
//输出：0