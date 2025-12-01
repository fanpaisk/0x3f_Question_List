package G栈;

import java.util.ArrayDeque;
import java.util.Deque;

public class 合法括号字符串RBS {
    /// 1190第一种做法
    ///
    public String reverseParentheses1(String s) {
        char[] charArray = s.toCharArray();
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '(') {
                deque.push(i);
            }else if (charArray[i] == ')') {
                Integer start = deque.pop();
                reverseHelper(charArray,start+1,i-1);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '('||charArray[i] == ')') {
                continue;
            }
            stringBuilder.append(charArray[i]);
        }
        return stringBuilder.toString();
    }
    public void reverseHelper(char[]chars, int start, int end) {
        for (int i = start, j = end; i < j; i++, j--) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }
    }
    /// 1190第二种做法
    /// 当左括号时将当前字符串视为前面遗留的字符串入栈，当前字符串清空
    /// 当右括号时出栈得到其匹配的左括号的前面遗留字符串和当前字符串结合获得新的当前字符串
    public String reverseParentheses2(String s) {
        //存的是前面遗留下来的字符串
        Deque<StringBuilder> deque = new ArrayDeque<>();
        //当前字符串
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                deque.push(stringBuilder);
                stringBuilder = new StringBuilder();
            }else if (s.charAt(i) == ')') {
                StringBuilder reverse = stringBuilder.reverse();
                StringBuilder pop = deque.pop();
                stringBuilder=pop.append(reverse);
            }else {
                stringBuilder.append(s.charAt(i));
            }
        }
        return stringBuilder.toString();
    }
    public int scoreOfParentheses(String s) {
        Deque<Integer> deque = new ArrayDeque<>();
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                deque.push(0);
            }else if (s.charAt(i) == ')') {
                int num = deque.pop();
                num=Math.max(num*2,1);
                if (deque.isEmpty()) {
                    result+=num;
                }else {
                    Integer pop = deque.pop();
                    deque.push(pop+num);
                }
            }
        }
        return result;
    }
}
//1190. 反转每对括号间的子串
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给出一个字符串 s（仅含有小写英文字母和括号）。
//
//请你按照从括号内到外的顺序，逐层反转每对匹配括号中的字符串，并返回最终的结果。
//
//注意，您的结果中 不应 包含任何括号。
//
//
//
//示例 1：
//
//输入：s = "(abcd)"
//输出："dcba"
//示例 2：
//
//输入：s = "(u(love)i)"
//输出："iloveu"
//解释：先反转子字符串 "love" ，然后反转整个字符串。
//示例 3：
//
//输入：s = "(ed(et(oc))el)"
//输出："leetcode"
//解释：先反转子字符串 "oc" ，接着反转 "etco" ，然后反转整个字符串。856. 括号的分数
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个平衡括号字符串 S，按下述规则计算该字符串的分数：
//
//() 得 1 分。
//AB 得 A + B 分，其中 A 和 B 是平衡括号字符串。
//(A) 得 2 * A 分，其中 A 是平衡括号字符串。
//
//
//示例 1：
//
//输入： "()"
//输出： 1
//示例 2：
//
//输入： "(())"
//输出： 2
//示例 3：
//
//输入： "()()"
//输出： 2
//示例 4：
//
//输入： "(()
