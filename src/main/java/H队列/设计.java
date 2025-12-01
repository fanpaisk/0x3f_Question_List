package H队列;

import java.util.ArrayDeque;
import java.util.Deque;

public class 设计 {
    Deque<Integer> dequeLeft = new ArrayDeque<>();
    Deque<Integer> dequeRight = new ArrayDeque<>();
    public 设计() {

    }

    public void pushFront(int val) {
        dequeLeft.addFirst(val);
        if (dequeLeft.size()==dequeRight.size()+1) {
            Integer i = dequeLeft.removeLast();
            dequeRight.addFirst(i);
        }
    }

    public void pushMiddle(int val) {
        if (dequeLeft.size()==dequeRight.size()) {
            dequeRight.addFirst(val);
        }else if (dequeRight.size()==dequeLeft.size()+1) {
            dequeLeft.addLast(val);
        }
    }

    public void pushBack(int val) {
        dequeRight.addLast(val);
        if (dequeRight.size()==dequeLeft.size()+2) {
            Integer i = dequeRight.removeFirst();
            dequeLeft.addLast(i);
        }
    }

    public int popFront() {
        if (dequeLeft.isEmpty()&&dequeRight.size()==0) {
            return -1;
        }else if (dequeLeft.size()==0) {
            return dequeRight.pop();
        }
        Integer i = dequeLeft.removeFirst();
        if (dequeLeft.size()+2==dequeRight.size()) {
            Integer i1 = dequeRight.removeFirst();
            dequeLeft.addLast(i1);
        }
        return i;
    }

    public int popMiddle() {
        if (dequeRight.isEmpty()&&dequeLeft.size()==0) {
            return -1;
        }
        if (dequeLeft.size()==dequeRight.size()) {
            return dequeLeft.removeLast();
        }
        return dequeRight.removeFirst();

    }

    public int popBack() {
        if (dequeRight.isEmpty()&&dequeLeft.size()==0) {
            return -1;
        }
        Integer i = dequeRight.removeLast();
        if (dequeLeft.size()==dequeRight.size()+1) {
            Integer i1 = dequeLeft.removeLast();
            dequeRight.addFirst(i1);
        }
        return i;
    }
}
//1670. 设计前中后队列
//        中等
//请你设计一个队列，支持在前，中，后三个位置的 push 和 pop 操作。
//请你完成 FrontMiddleBack 类
//FrontMiddleBack() 初始化队列。
//void pushFront(int val) 将 val 添加到队列的 最前面 。
//void pushMiddle(int val) 将 val 添加到队列的 正中间 。
//void pushBack(int val) 将 val 添加到队里的 最后面 。
//int popFront() 将 最前面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//int popMiddle() 将 正中间 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//int popBack() 将 最后面 的元素从队列中删除并返回值，如果删除之前队列为空，那么返回 -1 。
//请注意当有 两个 中间位置的时候，选择靠前面的位置进行操作。比方说：
//将 6 添加到 [1, 2, 3, 4, 5] 的中间位置，结果数组为 [1, 2, 6, 3, 4, 5] 。
//从 [1, 2, 3, 4, 5, 6] 的中间位置弹出元素，返回 3 ，数组变为 [1, 2, 4, 5, 6] 。
//        ["FrontMiddleBackQueue", "pushFront", "pushBack", "pushMiddle", "pushMiddle", "popFront", "popMiddle", "popMiddle", "popBack", "popFront"]
//        [[], [1], [2], [3], [4], [], [], [], [], []]
//输出：
//        [null, null, null, null, null, 1, 3, 4, 2, -1]
//FrontMiddleBackQueue q = new FrontMiddleBackQueue();
//q.pushFront(1);   // [1]
//q.pushBack(2);    // [1, 2]
//q.pushMiddle(3);  // [1, 3, 2]
//q.pushMiddle(4);  // [1, 4, 3, 2]
//q.popFront();     // 返回 1 -> [4, 3, 2]
//q.popMiddle();    // 返回 3 -> [4, 2]
//q.popMiddle();    // 返回 4 -> [2]
//q.popBack();      // 返回 2 -> []
//q.popFront();     // 返回 -1 -> [] （队列为空）
