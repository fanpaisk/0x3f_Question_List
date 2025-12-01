package I堆;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class 第k小第k大 {
    public int nthUglyNumber(int n) {
        Set<Long> hashSet = new HashSet<>();
        PriorityQueue<Long> priorityQueue = new PriorityQueue<>();
        hashSet.add(1L);
        priorityQueue.add(1L);
        long res = 0;
        while (n>0){
            Long remove = priorityQueue.remove();
            res=remove;
            n--;
            if (!hashSet.contains(remove*2)){
                hashSet.add(remove*2);
                priorityQueue.add(remove*2);
            }
            if (!hashSet.contains(remove*3)){
                hashSet.add(remove*3);
                priorityQueue.add(remove*3);
            }
            if (!hashSet.contains(remove*5)){
                hashSet.add(remove*5);
                priorityQueue.add(remove*5);
            }
        }
        return (int) res;
    }
}
//264. 丑数 II
//中等
//        相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数 n ，请你找出并返回第 n 个 丑数 。
//
//丑数 就是质因子只包含 2、3 和 5 的正整数。
//
//
//
//示例 1：
//
//输入：n = 10
//输出：12
//解释：[1, 2, 3, 4, 5, 6, 8, 9, 10, 12] 是由前 10 个丑数组成的序列。