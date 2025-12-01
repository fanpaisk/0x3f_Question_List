package G栈;

import java.util.*;

public class 基础 {
    public List<String> buildArray(int[] target, int n) {
        int index=0;
        int i=1;
        List<String> list = new ArrayList<>();
        while (i++<=n&&index<target.length) {
            if (i<target[index]){
                list.add("push");
                list.add("pop");
            }else if (i==target[index]){
                list.add("push");
                index++;
            }
        }
        return list;
    }
    public boolean backspaceCompare(String s, String t) {
        StringBuilder S = new StringBuilder();
        StringBuilder T = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '#') {
                if (!S.isEmpty()) {
                    S.deleteCharAt(S.length() - 1);
                }
            }else {
                S.append(s.charAt(i));
            }
        }
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == '#') {
                if (!T.isEmpty()) {
                    T.deleteCharAt(T.length() - 1);
                }
            }else {
                T.append(t.charAt(i));
            }
        }
        return S.toString().equals(T.toString());
    }
    public String removeStars(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!stringBuilder.isEmpty()&&s.charAt(i) == '*') {
                stringBuilder.deleteCharAt(stringBuilder.length() - 1);
            }else {
                stringBuilder.append(s.charAt(i));
            }
        }
        return stringBuilder.toString();
    }
    public long calculateScore(String s) {
        Map<Character, Deque<Integer>> hashMap = new HashMap<>();
        long score = 0;
        for (int i = 0; i < s.length(); i++) {
            char target = (char) ((25+'a')-(s.charAt(i)-'a'));
            if (hashMap.containsKey(target)) {
                Deque<Integer> Deque = hashMap.get(target);
                score+=i-Deque.pop();
                if (Deque.isEmpty()) {
                    hashMap.remove(target);
                }
            }else {
                Deque<Integer> Deque = hashMap.getOrDefault(s.charAt(i), new ArrayDeque<>());
                Deque.push(i);
                hashMap.put(s.charAt(i), Deque);
            }
        }
        return score;
    }
}
//1441. 用栈操作构建数组
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个数组 target 和一个整数 n。
//
//给你一个空栈和两种操作：
//
//        "Push"：将一个整数加到栈顶。
//        "Pop"：从栈顶删除一个整数。
//同时给定一个范围 [1, n] 中的整数流。
//
//使用两个栈操作使栈中的数字（从底部到顶部）等于 target。你应该遵循以下规则：
//
//如果整数流不为空，从流中选取下一个整数并将其推送到栈顶。
//如果栈不为空，弹出栈顶的整数。
//如果，在任何时刻，栈中的元素（从底部到顶部）等于 target，则不要从流中读取新的整数，也不要对栈进行更多操作。
//请返回遵循上述规则构建 target 所用的操作序列。如果存在多个合法答案，返回 任一 即可。844. 比较含退格的字符串
//简单
//相关标签
//premium lock icon
//相关企业
//给定 s 和 t 两个字符串，当它们分别被输入到空白的文本编辑器后，如果两者相等，返回 true 。# 代表退格字符。
//
//注意：如果对空文本输入退格字符，文本继续为空。
//
//
//
//示例 1：
//
//输入：s = "ab#c", t = "ad#c"
//输出：true
//解释：s 和 t 都会变成 "ac"。
//示例 2：
//
//输入：s = "ab##", t = "c#d#"
//输出：true
//解释：s 和 t 都会变成 ""。2390. 从字符串中移除星号
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个包含若干星号 * 的字符串 s 。
//
//在一步操作中，你可以：
//
//选中 s 中的一个星号。
//移除星号 左侧 最近的那个 非星号 字符，并移除该星号自身。
//返回移除 所有 星号之后的字符串。
//
//注意：
//
//生成的输入保证总是可以执行题面中描述的操作。
//可以证明结果字符串是唯一的。
//
//
//示例 1：
//
//输入：s = "leet**cod*e"
//输出："lecoe"
//解释：从左到右执行移除操作：
//- 距离第 1 个星号最近的字符是 "leet**cod*e" 中的 't' ，s 变为 "lee*cod*e" 。
//- 距离第 2 个星号最近的字符是 "lee*cod*e" 中的 'e' ，s 变为 "lecod*e" 。
//- 距离第 3 个星号最近的字符是 "lecod*e" 中的 'd' ，s 变为 "lecoe" 。
//不存在其他星号，返回 "lecoe" 。3412. 计算字符串的镜像分数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个字符串 s。
//
//英文字母中每个字母的 镜像 定义为反转字母表之后对应位置上的字母。例如，'a' 的镜像是 'z'，'y' 的镜像是 'b'。
//
//最初，字符串 s 中的所有字符都 未标记 。
//
//字符串 s 的初始分数为 0 ，你需要对其执行以下过程：
//
//从左到右遍历字符串。
//对于每个下标 i ，找到距离最近的 未标记 下标 j，下标 j 需要满足 j < i 且 s[j] 是 s[i] 的镜像。然后 标记 下标 i 和 j，总分加上 i - j 的值。
//如果对于下标 i，不存在满足条件的下标 j，则跳过该下标，继续处理下一个下标，不需要进行标记。
//返回最终的总分。
//
//
//
//示例 1：
//
//输入： s = "aczzx"
//
//输出： 5
//
//解释：
//
//i = 0。没有符合条件的下标 j，跳过。
//i = 1。没有符合条件的下标 j，跳过。
//i = 2。距离最近的符合条件的下标是 j = 0，因此标记下标 0 和 2，然后将总分加上 2 - 0 = 2 。
//i = 3。没有符合条件的下标 j，跳过。
//i = 4。距离最近的符合条件的下标是 j = 1，因此标记下标 1 和 4，然后将总分加上 4 - 1 =