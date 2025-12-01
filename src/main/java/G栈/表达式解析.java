package G栈;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class 表达式解析 {
//    public int calculate(String s) {
//        Deque<Integer> stack = new ArrayDeque<>();
//        String string = "+" + s;
//        int l = 0;
//        StringBuilder stringBuilder = new StringBuilder();
//        while (l < string.length()) {
//            char c = string.charAt(l);
//            l++;
//            while (l < string.length() && string.charAt(l) != '+' && string.charAt(l) != '-' && string.charAt(l) != '*' && string.charAt(l) != '/') {
//                stringBuilder.append(string.charAt(l));
//                l++;
//            }
//            int temp = Integer.parseInt(stringBuilder.toString().trim());
//            stringBuilder.delete(0, stringBuilder.length());
//            if (c == '+') {
//                stack.push(temp);
//            } else if (c == '-') {
//                stack.push(-temp);
//            } else if (c == '*') {
//                Integer pop = stack.pop();
//                stack.push(temp * pop);
//            } else if (c == '/') {
//                Integer pop = stack.pop();
//                stack.push(pop / temp);
//            }
//        }
//        int res = 0;
//        while (!stack.isEmpty()) {
//            res += stack.pop();
//        }
//        return res;
//    }
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        String string = "+" + s;
        char[] charArray = string.toCharArray();
        int l = 0;
        StringBuilder stringBuilder = new StringBuilder();

        stack.push((int) string.charAt(l));
        while (l < charArray.length && charArray[l]!= '('&&charArray[l]!= ')') {
            char c = string.charAt(l);
            l++;
            while (l < string.length() && string.charAt(l) != '+' && string.charAt(l) != '-' && string.charAt(l) != '*' && string.charAt(l) != '/') {
                stringBuilder.append(string.charAt(l));
                l++;
            }
            int temp = Integer.parseInt(stringBuilder.toString().trim());
            stringBuilder.delete(0, stringBuilder.length());
            if (c == '+') {
                stack.push(temp);
            } else if (c == '-') {
                stack.push(-temp);
            }
        }
        int res = 0;
        while (!stack.isEmpty()) {
            res += stack.pop();
        }


        return res;
    }

//    public int calculate0(String s) {
//        char[] charArray = s.toCharArray();
//        int start = 0;
//        int l=0;
//        int num = 0;
//        Deque<Integer> stack = new ArrayDeque<>();
//        while (l < charArray.length) {
//            while (l < charArray.length && charArray[l]!= '('&&charArray[l]!= ')') {
//                l++;
//            }
//            num += calculate;
//            if (charArray[l]=='(') {
//                stack.push(calculate);
//                num=0;
//                start=l+1;
//            }else if (charArray[l]==')') {
//                Integer pop = stack.pop();
//                num=calculate+pop;
//
//            }
//        }
//    }
}
//227. 基本计算器 II
//中等
//        相关标签
//premium lock icon
//        相关企业
//给你一个字符串表达式 s ，请你实现一个基本计算器来计算并返回它的值。
//
//整数除法仅保留整数部分。
//
//你可以假设给定的表达式总是有效的。所有中间结果将在 [-231, 231 - 1] 的范围内。
//
//注意：不允许使用任何将字符串作为数学表达式计算的内置函数，比如 eval() 。
//
//
//
//示例 1：
//
//输入：s = "3+2*2"
//输出：7
//示例 2：
//
//输入：s = " 3/2 "
//输出：1
//示例 3：
//
//输入：s = " 3+5 / 2 "
//输出：5224. 基本计算器
//困难
//相关标签
//premium lock icon
//相关企业
//给你一个字符串表达式 s ，请你实现一个基本计算器来计算并返回它的值。
//
//注意:不允许使用任何将字符串作为数学表达式计算的内置函数，比如 eval() 。
//
//
//
//示例 1：
//
//输入：s = "1 + 1"
//输出：2
//示例 2：
//
//输入：s = " 2-1 + 2 "
//输出：3
//示例 3：
//
//输入：s = "(1+(4+5+2)-3)+(6+8)"
//输出：23
//
//
//提示：
//
//1 <= s.length <= 3 * 105
//s 由数字、'+'、'-'、'('、')'、和 ' ' 组成
//s 表示一个有效的表达式
//'+' 不能用作一元运算(例如， "+1" 和 "+(2 + 3)" 无效)
//'-' 可以用作一元运算(即 "-1" 和 "-(2 + 3)" 是有效的)
//输入中不存在两个连续的操作符
//每个数字和运行的计算将适合于一个有符号的 32位 整数