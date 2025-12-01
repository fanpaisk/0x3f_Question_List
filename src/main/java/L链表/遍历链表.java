package L链表;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class 遍历链表 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode prev = head;
        ListNode curr = head.next;
        if (curr == null) {
            return new int[]{-1, -1};
        }
        ListNode next = curr.next;
        if (next == null) {
            return new int[]{-1, -1};
        }
        int[] res = new int[2];
        int index = 0;
        List<Integer> list = new ArrayList<>();
        while (next != null) {
             if ((curr.val<prev.val&&curr.val<next.val)||(curr.val>prev.val&&curr.val>next.val)) {
                list.add(index);
             }
             curr = curr.next;
             next = next.next;
             prev = prev.next;
             index++;
        }
        if (list.size()<2) {
            return new int[]{-1, -1};
        }
        res[1]=list.get(list.size()-1)-list.get(0);
        int min=Integer.MAX_VALUE;
        for (int i = 0; i < list.size()-1; i++) {
            if (list.get(i+1)-list.get(i)<min) {
                min=list.get(i+1)-list.get(i);
            }
        }
        res[0]=min;
        return res;
    }
    public int numComponents(ListNode head, int[] nums) {
        ListNode l=head;
        Set<Integer> hashSet = new HashSet<>();
        for (int num : nums) {
            hashSet.add(num);
        }
        int res = 0;
        while (l != null&&!hashSet.contains(l.val)) {
            l=l.next;
        }
        while (l!=null) {
            while (l!=null&&hashSet.contains(l.val)) {
                l=l.next;
            }
            res++;
            while (l!=null&&!hashSet.contains(l.val)) {
                l=l.next;
            }
        }
        return res;
    }
}
//2058. 找出临界点之间的最小和最大距离
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//链表中的 临界点 定义为一个 局部极大值点 或 局部极小值点 。
//
//如果当前节点的值 严格大于 前一个节点和后一个节点，那么这个节点就是一个  局部极大值点 。
//
//如果当前节点的值 严格小于 前一个节点和后一个节点，那么这个节点就是一个  局部极小值点 。
//
//注意：节点只有在同时存在前一个节点和后一个节点的情况下，才能成为一个 局部极大值点 / 极小值点 。
//
//给你一个链表 head ，返回一个长度为 2 的数组 [minDistance, maxDistance] ，其中 minDistance 是任意两个不同临界点之间的最小距离，maxDistance 是任意两个不同临界点之间的最大距离。如果临界点少于两个，则返回 [-1，-1] 。
//817. 链表组件
//        中等
//相关标签
//premium lock icon
//        相关企业
//给定链表头结点 head，该链表上的每个结点都有一个 唯一的整型值 。同时给定列表 nums，该列表是上述链表中整型值的一个子集。
//
//返回列表 nums 中组件的个数，这里对组件的定义为：链表中一段最长连续结点的值（该值必须在列表 nums 中）构成的集合。