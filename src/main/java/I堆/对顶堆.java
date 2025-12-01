package I堆;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

public class 对顶堆 {
    /// 普通对顶堆，自定义排序需要注意一下
//    class Node {
//        int score;
//        String name;
//
//        public Node(int score, String name) {
//            this.score = score;
//            this.name = name;
//        }
//    }
//    PriorityQueue<Node> priorityQueue;
//    PriorityQueue<Node> priorityQueueHelper;
//    public 对顶堆() {
//        priorityQueue = new PriorityQueue<>(
//                Comparator
//                        .comparingInt((Node n) -> -n.score)
//                        .thenComparing(n -> n.name)
//        );
//        priorityQueueHelper = new PriorityQueue<>(
//                Comparator
//                        .comparingInt((Node n) -> n.score)
//                        .thenComparing(n -> n.name, Comparator.reverseOrder())
//        );
//    }
//
//    public void add(String name, int score) {
//        priorityQueueHelper.add(new Node(score, name));
//        priorityQueue.add(priorityQueueHelper.poll());
//    }
//
//    public String get() {
//        Node poll = priorityQueue.poll();
//        priorityQueueHelper.add(poll);
//        return poll.name;
//    }

    //TODO 对顶堆+懒删除堆(对顶堆添加一个删除的方法，这个过程用到懒删除).
    // 对顶堆的最大堆和最小堆替换成懒删除堆，然后添加remove方法即可，注意对两个堆的size平衡的维护。O(nlogk)。
    public double[] medianSlidingWindow(int[] nums, int k) {
        对顶堆 寻找中位数对顶堆 = new 对顶堆();
        for (int i = 0; i < k - 1; i++) {
            寻找中位数对顶堆.addNum(nums[i]);
        }
        double[] res = new double[nums.length - k + 1];
        int index = 0;
        for (int i = k - 1; i < nums.length; i++) {
            寻找中位数对顶堆.addNum(nums[i]);
            double median = 寻找中位数对顶堆.findMedian();
            res[index++] = median;
            寻找中位数对顶堆.remove(nums[i - k + 1]);
        }
        return res;
    }

    LazyHeap lazyMaxHeap;
    LazyHeap lazyMinHeap;

    public 对顶堆() {
        lazyMinHeap=new LazyHeap(Integer::compare);
        lazyMaxHeap=new LazyHeap((a,b)->Integer.compare(b,a));
    }

    public void addNum(int num) {
        if (lazyMaxHeap.size()==lazyMinHeap.size()){
            lazyMinHeap.push(num);
            int poll = lazyMinHeap.pop();
            lazyMaxHeap.push(poll);
        }else {
            lazyMaxHeap.push(num);
            int poll = lazyMaxHeap.pop();
            lazyMinHeap.push(poll);
        }
    }

    public double findMedian () {
        if (lazyMinHeap.size()==lazyMaxHeap.size()){
            int peek=0;
            int peek1=0;
            if (!lazyMinHeap.isEmpty()) {
                 peek = lazyMinHeap.top();
            }
            if (!lazyMaxHeap.isEmpty()) {
                 peek1 = lazyMaxHeap.top();
            }
            return (double) ((long)peek + peek1) /2;
        }
        return lazyMaxHeap.top();
    }

    public void remove(int num) {
        if (num<=lazyMaxHeap.top()){
            lazyMaxHeap.remove(num);
            if (lazyMaxHeap.size()==lazyMinHeap.size()-1){
                int pop = lazyMinHeap.pop();
                lazyMaxHeap.push(pop);
            }
        }else {
            lazyMinHeap.remove(num);
            if (lazyMinHeap.size()==lazyMaxHeap.size()-2){
                int pop = lazyMaxHeap.pop();
                lazyMinHeap.push(pop);
            }
        }
    }

}

//2102. 序列顺序查询
//        困难
//相关标签
//premium lock icon
//        相关企业
//提示
//一个观光景点由它的名字 name 和景点评分 score 组成，其中 name 是所有观光景点中 唯一 的字符串，score 是一个整数。景点按照最好到最坏排序。景点评分 越高 ，这个景点越好。如果有两个景点的评分一样，那么 字典序较小 的景点更好。
//
//你需要搭建一个系统，查询景点的排名。初始时系统里没有任何景点。这个系统支持：
//
//添加 景点，每次添加 一个 景点。
//查询 已经添加景点中第 i 好 的景点，其中 i 是系统目前位置查询的次数（包括当前这一次）。
//比方说，如果系统正在进行第 4 次查询，那么需要返回所有已经添加景点中第 4 好的。
//注意，测试数据保证 任意查询时刻 ，查询次数都 不超过 系统中景点的数目。
//
//请你实现 SORTracker 类：
//
//SORTracker() 初始化系统。
//void add(string name, int score) 向系统中添加一个名为 name 评分为 score 的景点。
//string get() 查询第 i 好的景点，其中 i 是目前系统查询的次数（包括当前这次查询）。