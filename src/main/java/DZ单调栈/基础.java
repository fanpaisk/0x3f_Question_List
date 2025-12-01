package DZ单调栈;

import java.util.*;

public class 基础 {
//    List<Integer> list;
//    Stack<Integer> stack;
//    public 遍历() {
//        list = new ArrayList<>();
//        stack = new Stack<>();
//    }
//    public int next(int price) {
//        list.add(price);
//        while (!stack.isEmpty() &&list.get(stack.peek()) <= price) {
//            stack.pop();
//        }
//        Integer peekIndex = -1;
//        if (!stack.isEmpty()) {
//            peekIndex = stack.peek();
//        }
//        stack.push(list.size() - 1);
//        return list.size() -peekIndex-1;
//    }
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public int[] nextLargerNodes(ListNode head) {
        Stack<Integer> stack = new Stack<>();
        int index = 0;
        int len=0;
        ListNode cur = head;
        while (cur != null) {
            len++;
            cur = cur.next;
        }
        int[] arr = new int[len];
        while (head != null) {
            arr[index++] = head.val;
            head = head.next;
        }
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                Integer pop = stack.pop();
                res[pop]=arr[i];
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            Integer pop = stack.pop();
            res[pop]=0;
        }
        return res;
    }
}
//901. 股票价格跨度
//        中等
//相关标签
//premium lock icon
//        相关企业
//设计一个算法收集某些股票的每日报价，并返回该股票当日价格的 跨度 。
//
//当日股票价格的 跨度 被定义为股票价格小于或等于今天价格的最大连续日数（从今天开始往回数，包括今天）。
//
//例如，如果未来 7 天股票的价格是 [100,80,60,70,60,75,85]，那么股票跨度将是 [1,1,1,2,1,4,6] 。
//
//实现 StockSpanner 类：
//
//StockSpanner() 初始化类对象。
//int next(int price) 给出今天的股价 price ，返回该股票当日价格的 跨度 。
//
//
//示例：
//
//输入：
//        ["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
//        [[], [100], [80], [60], [70], [60], [75], [85]]
//输出：
//        [null, 1, 1, 1, 2, 1, 4, 6]1019. 链表中的下一个更大节点
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给定一个长度为 n 的链表 head
//
//对于列表中的每个节点，查找下一个 更大节点 的值。也就是说，对于每个节点，找到它旁边的第一个节点的值，这个节点的值 严格大于 它的值。
//
//返回一个整数数组 answer ，其中 answer[i] 是第 i 个节点( 从1开始 )的下一个更大的节点的值。如果第 i 个节点没有下一个更大的节点，设置 answer[i] = 0 。
//
//
//
//示例 1：
//
//
//
//输入：head = [2,1,5]
//输出：[5,5,0]