package I堆;

import java.util.Arrays;
import java.util.PriorityQueue;

public class 反悔堆 {
    public int magicTower(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if (sum < 0) {
            return -1;
        }
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        int cur = 0;
        int res = 0;
        for (int num : nums) {
            if (num > 0) {
                cur += num;
            } else {
                cur += num;
                priorityQueue.add(cur);
                while (cur < 0) {
                    Integer poll = priorityQueue.poll();
                    cur -= poll;
                    res++;
                }
            }
        }
        return res;
    }
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> o2 - o1);
        int i=0;
        for (; i < heights.length-1; i++) {
            if (heights[i] > heights[i+1]) {
                continue;
            }
            bricks-=heights[i+1]-heights[i];
            priorityQueue.add(heights[i+1]-heights[i]);
            if (bricks >=0) {
                continue;
            }else {
                if (ladders>0){
                    ladders--;
                        Integer poll = priorityQueue.poll();
                        bricks+=poll;
                    continue;
                }else {
                    break;
                }
            }
        }
        return  i;
    }
    public int scheduleCourse(int[][] courses) {
        int res = 0;
        int cur = 0;
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> o2 - o1);
        Arrays.sort(courses,
                (o1, o2) -> o1[1] - o2[1]);
        for (int i = 0; i < courses.length; i++) {
            cur += courses[i][0];
            priorityQueue.add(courses[i][0]);
            if (cur <courses[i][1] ) {
                res++;
                continue;
            }
            if (!priorityQueue.isEmpty()) {
                if (courses[i][0] >= priorityQueue.peek()) {
                    break;
                }else {
                    cur-=priorityQueue.poll();
                }
            }else {
                break;
            }
        }
        return res;
    }
}
//LCP 30. 魔塔游戏
//        中等
//相关标签
//premium lock icon
//        相关企业
//小扣当前位于魔塔游戏第一层，共有 N 个房间，编号为 0 ~ N-1。每个房间的补血道具/怪物对于血量影响记于数组 nums，其中正数表示道具补血数值，即血量增加对应数值；负数表示怪物造成伤害值，即血量减少对应数值；0 表示房间对血量无影响。
//
//小扣初始血量为 1，且无上限。假定小扣原计划按房间编号升序访问所有房间补血/打怪，为保证血量始终为正值，小扣需对房间访问顺序进行调整，每次仅能将一个怪物房间（负数的房间）调整至访问顺序末尾。请返回小扣最少需要调整几次，才能顺利访问所有房间。若调整顺序也无法访问完全部房间，请返回 -1。

//1642. 可以到达的最远建筑
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 heights ，表示建筑物的高度。另有一些砖块 bricks 和梯子 ladders 。
//
//你从建筑物 0 开始旅程，不断向后面的建筑物移动，期间可能会用到砖块或梯子。
//
//当从建筑物 i 移动到建筑物 i+1（下标 从 0 开始 ）时：
//
//如果当前建筑物的高度 大于或等于 下一建筑物的高度，则不需要梯子或砖块
//如果当前建筑的高度 小于 下一个建筑的高度，您可以使用 一架梯子 或 (h[i+1] - h[i]) 个砖块
//如果以最佳方式使用给定的梯子和砖块，返回你可以到达的最远建筑物的下标（下标 从 0 开始 ）。

//630. 课程表 III
//困难
//相关标签
//premium lock icon
//相关企业
//提示
//这里有 n 门不同的在线课程，按从 1 到 n 编号。给你一个数组 courses ，其中 courses[i] = [durationi, lastDayi] 表示第 i 门课将会 持续 上 durationi 天课，并且必须在不晚于 lastDayi 的时候完成。
//
//你的学期从第 1 天开始。且不能同时修读两门及两门以上的课程。
//
//返回你最多可以修读的课程数目。