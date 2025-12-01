package G栈;

import java.util.*;

public class 邻项相消 {
    public int minLength(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!stack.isEmpty() && c == 'B' && stack.peek() == 'A') {
                stack.pop();
            } else if (!stack.isEmpty() && c == 'D' && stack.peek() == 'C') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        return stack.size();
    }

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((!stack.isEmpty() && stack.charAt(stack.length() - 1) == (char) ('a' + ((c - 'a' + 1) + 26) % 26))
                    || (!stack.isEmpty() && stack.charAt(stack.length() - 1) == (char) ('a' + ((c - 'a' - 1) + 26) % 26))) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }

    public int minDeletion(int[] nums) {
        if (nums.length == 0) return 0;
        List<Integer> res = new ArrayList<>();
        //l为nums的当前位
        int l = 1;
        //i为res的当前位
        int i = 1;
        res.add(nums[0]);
        while (l < nums.length) {
            if (i % 2 == 1) {
                while (l < nums.length&& nums[l] == res.get(res.size() - 1)) {
                    l++;
                }
                if (l==nums.length) {
                    break;
                }
            }
            res.add(nums[l]);
            l++;
            i++;
        }
        if (res.size()%2 == 1) {
            return nums.length-res.size()+1;
        }
        return nums.length-res.size();
    }
    public int minAddToMakeValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c =='(') {
                stack.push('(');
            }else if ( c == ')') {
                if (!stack.isEmpty()&&stack.peek() == '(') {
                    stack.pop();
                }else {
                    stack.push(c);
                }
            }
        }
        return stack.size();
    }
    public String removeDuplicates(String s, int k) {
        Deque<int[]> deque = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if (!deque.isEmpty()) {
                int c = deque.peek()[0];
                if (s.charAt(i) == (char) (c+'a')) {
                    deque.peek()[1] = deque.peek()[1] + 1;
                    if (deque.peek()[1] == k) {
                        deque.pop();
                    }
                } else {
                    deque.push(new int[]{s.charAt(i) - 'a', 1});
                }
            }else {
                deque.push(new int[]{s.charAt(i)-'a',1});
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        while (!deque.isEmpty()) {
            int[] arr = deque.pop();
            for (int i = 0; i < arr[1]; i++) {
                stringBuilder.append((char)('a'+arr[0]));
            }
        }
        return stringBuilder.reverse().toString();
    }
}
//2696. 删除子串后的字符串最小长度
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个仅由 大写 英文字符组成的字符串 s 。
//
//你可以对此字符串执行一些操作，在每一步操作中，你可以从 s 中删除 任一个 "AB" 或 "CD" 子字符串。
//
//通过执行操作，删除所有 "AB" 和 "CD" 子串，返回可获得的最终字符串的 最小 可能长度。
//
//注意，删除子串后，重新连接出的字符串可能会产生新的 "AB" 或 "CD" 子串。
//
//
//
//示例 1：
//
//输入：s = "ABFCACDB"
//输出：2
//解释：你可以执行下述操作：
//- 从 "ABFCACDB" 中删除子串 "AB"，得到 s = "FCACDB" 。
//- 从 "FCACDB" 中删除子串 "CD"，得到 s = "FCAB" 。
//- 从 "FCAB" 中删除子串 "AB"，得到 s = "FC" 。
//最终字符串的长度为 2 。
//可以证明 2 是可获得的最小长度。3561. 移除相邻字符
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个由小写英文字母组成的字符串 s。
//
//你 必须 在字符串 s 中至少存在两个 连续 字符时，反复执行以下操作：
//
//移除字符串中 最左边 的一对按照字母表 连续 的相邻字符（无论是按顺序还是逆序，例如 'a' 和 'b'，或 'b' 和 'a'）。
//将剩余字符向左移动以填补空隙。
//当无法再执行任何操作时，返回最终的字符串。
//
//注意：字母表是循环的，因此 'a' 和 'z' 也视为连续。2216. 美化数组的最少删除数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个下标从 0 开始的整数数组 nums ，如果满足下述条件，则认为数组 nums 是一个 美丽数组 ：
//
//nums.length 为偶数
//对所有满足 i % 2 == 0 的下标 i ，nums[i] != nums[i + 1] 均成立
//注意，空数组同样认为是美丽数组。
//
//你可以从 nums 中删除任意数量的元素。当你删除一个元素时，被删除元素右侧的所有元素将会向左移动一个单位以填补空缺，而左侧的元素将会保持 不变 。
//
//返回使 nums 变为美丽数组所需删除的 最少 元素数目。1209. 删除字符串中的所有相邻重复项 II
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s，「k 倍重复项删除操作」将会从 s 中选择 k 个相邻且相等的字母，并删除它们，使被删去的字符串的左侧和右侧连在一起。
//
//你需要对 s 重复进行无限次这样的删除操作，直到无法继续为止。
//
//在执行完所有删除操作后，返回最终得到的字符串。
//
//本题答案保证唯一。
//
//
//
//示例 1：
//
//输入：s = "abcd", k = 2
//输出："abcd"
//解释：没有要删除的内容。
//示例 2：
//
//输入：s = "deeedbbcccbdaa", k = 3
//输出："aa"
//解释：
//先删除 "eee" 和 "ccc"，得到 "ddbbbdaa"
//再删除 "bbb"，得到 "dddaa"
//最后删除 "ddd"，得到 "aa"921. 使括号有效的最少添加
//中等
//相关标签
//premium lock icon
//相关企业
//只有满足下面几点之一，括号字符串才是有效的：
//
//它是一个空字符串，或者
//它可以被写成 AB （A 与 B 连接）, 其中 A 和 B 都是有效字符串，或者
//它可以被写作 (A)，其中 A 是有效字符串。
//给定一个括号字符串 s ，在每一次操作中，你都可以在字符串的任何位置插入一个括号
//
//例如，如果 s = "()))" ，你可以插入一个开始括号为 "(()))" 或结束括号为 "())))" 。
//返回 为使结果字符串 s 有效而必须添加的最少括号数。1209. 删除字符串中的所有相邻重复项 II
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s，「k 倍重复项删除操作」将会从 s 中选择 k 个相邻且相等的字母，并删除它们，使被删去的字符串的左侧和右侧连在一起。
//
//你需要对 s 重复进行无限次这样的删除操作，直到无法继续为止。
//
//在执行完所有删除操作后，返回最终得到的字符串。
//
//本题答案保证唯一。
//
//
//
//示例 1：
//
//输入：s = "abcd", k = 2
//输出："abcd"
//解释：没有要删除的内容。
//示例 2：
//
//输入：s = "deeedbbcccbdaa", k = 3
//输出："aa"
//解释：
//先删除 "eee" 和 "ccc"，得到 "ddbbbdaa"
//再删除 "bbb"，得到 "dddaa"
//最后删除 "ddd"，得到 "aa"
//示例 3：
//
//输入：s = "pbbcggttciiippooaais", k = 2
//输出："ps"