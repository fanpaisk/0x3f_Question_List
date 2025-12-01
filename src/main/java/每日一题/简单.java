package 每日一题;

import java.util.HashSet;
import java.util.Set;

public class 简单 {
    public boolean hasSameDigits(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        while (s.length() != 2) {
            stringBuilder.setLength(0);
            int r = 1;
            for (int l = 0; l < s.length() - 1; l++) {
                int a = (s.charAt(l) + s.charAt(r)) % 10;
                stringBuilder.append(a);
                r++;
            }
            s = stringBuilder.toString();
        }
        return s.charAt(0) == s.charAt(1);
    }

    public int totalMoney(int n) {
        int res = 0;
        int curWeekFirst = 0;
        for (int i = 1; i <= n; i++) {
            if ((i - 1) % 7 == 0) {
                curWeekFirst++;
                res += curWeekFirst;
            } else {
                res += i % 7 - 1 + curWeekFirst;
            }
        }
        return res;
    }

    long[] balance;

    public 简单(long[] balance) {
        this.balance = balance;
    }

    public boolean transfer(int account1, int account2, long money) {
        return deposit(account2, money) && withdraw(account1, money);
    }

    public boolean deposit(int account, long money) {
        if (balance.length - 1 < account) {
            return false;
        }
        balance[account] += money;
        return true;
    }

    public boolean withdraw(int account, long money) {
        if (balance.length - 1 < account) {
            return false;
        }
        if (balance[account] - money < 0) {
            return false;
        }
        balance[account] -= money;
        return true;
    }

    public int numberOfBeams(String[] bank) {
        int i = 0, r;
        int res = 0;
        while (i < bank.length) {
            while (i < bank.length && bank[i].indexOf("1") == 0) {
                i++;
            }
            r = i + 1;
            while (r < bank.length && bank[r].indexOf("1") == 0) {
                r++;
            }
            if (i >= bank.length || r >= bank.length) {
                break;
            }
            int countI = 0;
            for (int j = 0; j < bank[i].length(); j++) {
                if (bank[i].charAt(j) == '1') {
                    countI++;
                }
            }
            int countR = 0;
            for (int j = 0; j < bank[r].length(); j++) {
                if (bank[r].charAt(j) == '1') {
                    countR++;
                }
            }
            res += countI * countR;
            i = r;
        }
        return res;
    }

    public int countValidSelections(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if (sum % 2 != 0) {
            return 0;
        }
        int count = 0;
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                count += nums[i];
            } else {
                if (count == sum / 2) {
                    res += 2;
                } else if (count == sum / 2 + 1 || count == sum / 2 - 1) {
                    res++;
                }
            }
        }
        return res;
    }
    public int[] getSneakyNumbers(int[] nums) {
        Set<Integer> hashSet = new HashSet<>();
        int[] arr = new int[2];
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (hashSet.contains(nums[i])) {
                arr[index++] = nums[i];
            }else {
                hashSet.add(nums[i]);
            }
        }
        return arr;
    }
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            hashSet.add(nums[i]);
        }
        ListNode listNode = new ListNode();
        listNode.next = head;
        ListNode cur = head;
        ListNode prev = listNode;
        while (cur != null) {
            if (hashSet.contains(cur.val)) {
                prev.next = cur.next;
                cur.next = null;
                cur = prev.next;
            }else {
                prev=cur;
                cur = cur.next;
            }
        }
        return listNode.next;

    }
    public int countOperations(int num1, int num2) {
        int res = 0;
        while (num1!=0&&num2!=0) {
            if (num1>num2) {
                num1=num1-num2;
            }else {
                num2=num2-num1;
            }
            res++;
        }
        return res;
    }
    public int findFinalValue(int[] nums, int original) {
        int index=Integer.MIN_VALUE;
        Set<Integer> hashset=new HashSet<>();
        for(int num:nums){
            hashset.add(num);
        }
        while(hashset.contains(original)){
            original=original*2;
        }
        return original;
    }
}
//1716. 计算力扣银行的钱
//        简单
//相关标签
//premium lock icon
//        相关企业
//提示
//Hercy 想要为购买第一辆车存钱。他 每天 都往力扣银行里存钱。
//
//最开始，他在周一的时候存入 1 块钱。从周二到周日，他每天都比前一天多存入 1 块钱。在接下来每一个周一，他都会比 前一个周一 多存入 1 块钱。
//
//给你 n ，请你返回在第 n 天结束的时候他在力扣银行总共存了多少块钱。2043. 简易银行系统
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//你的任务是为一个很受欢迎的银行设计一款程序，以自动化执行所有传入的交易（转账，存款和取款）。银行共有 n 个账户，编号从 1 到 n 。每个账号的初始余额存储在一个下标从 0 开始的整数数组 balance 中，其中第 (i + 1) 个账户的初始余额是 balance[i] 。
//
//请你执行所有 有效的 交易。如果满足下面全部条件，则交易 有效 ：
//
//指定的账户数量在 1 和 n 之间，且
//取款或者转账需要的钱的总数 小于或者等于 账户余额。
//实现 Bank 类：
//
//Bank(long[] balance) 使用下标从 0 开始的整数数组 balance 初始化该对象。
//boolean transfer(int account1, int account2, long money) 从编号为 account1 的账户向编号为 account2 的账户转帐 money 美元。如果交易成功，返回 true ，否则，返回 false 。
//boolean deposit(int account, long money) 向编号为 account 的账户存款 money 美元。如果交易成功，返回 true ；否则，返回 false 。
//boolean withdraw(int account, long money) 从编号为 account 的账户取款 money 美元。如果交易成功，返回 true ；否则，返回 false 。2125. 银行中的激光束数量
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//银行内部的防盗安全装置已经激活。给你一个下标从 0 开始的二进制字符串数组 bank ，表示银行的平面图，这是一个大小为 m x n 的二维矩阵。 bank[i] 表示第 i 行的设备分布，由若干 '0' 和若干 '1' 组成。'0' 表示单元格是空的，而 '1' 表示单元格有一个安全设备。
//
//对任意两个安全设备而言，如果同时 满足下面两个条件，则二者之间存在 一个 激光束：
//
//两个设备位于两个 不同行 ：r1 和 r2 ，其中 r1 < r2 。
//满足 r1 < i < r2 的 所有 行 i ，都 没有安全设备 。
//激光束是独立的，也就是说，一个激光束既不会干扰另一个激光束，也不会与另一个激光束合并成一束。
//
//返回银行中激光束的总数量。3354. 使数组元素等于零
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 nums 。
//
//开始时，选择一个满足 nums[curr] == 0 的起始位置 curr ，并选择一个移动 方向 ：向左或者向右。
//
//此后，你需要重复下面的过程：
//
//如果 curr 超过范围 [0, n - 1] ，过程结束。
//如果 nums[curr] == 0 ，沿当前方向继续移动：如果向右移，则 递增 curr ；如果向左移，则 递减 curr 。
//如果 nums[curr] > 0:
//将 nums[curr] 减 1 。
//反转 移动方向（向左变向右，反之亦然）。
//沿新方向移动一步。
//如果在结束整个过程后，nums 中的所有元素都变为 0 ，则认为选出的初始位置和移动方向 有效 。
//
//返回可能的有效选择方案数目。3217. 从链表中移除在数组中存在的节点
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数数组 nums 和一个链表的头节点 head。从链表中移除所有存在于 nums 中的节点后，返回修改后的链表的头节点。
//
//
//
//示例 1：
//
//输入： nums = [1,2,3], head = [1,2,3,4,5]
//
//输出： [4,5]
//
//解释：
//
//
//
//移除数值为 1, 2 和 3 的节点。
//
//示例 2：
//
//输入： nums = [1], head = [1,2,1,2,1,2]
//
//输出： [2,2,2]
//
//解释：
//
//
//
//移除数值为 1 的节点。2169. 得到 0 的操作数
//简单
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个 非负 整数 num1 和 num2 。
//
//每一步 操作 中，如果 num1 >= num2 ，你必须用 num1 减 num2 ；否则，你必须用 num2 减 num1 。
//
//例如，num1 = 5 且 num2 = 4 ，应该用 num1 减 num2 ，因此，得到 num1 = 1 和 num2 = 4 。然而，如果 num1 = 4且 num2 = 5 ，一步操作后，得到 num1 = 4 和 num2 = 1 。
//返回使 num1 = 0 或 num2 = 0 的 操作数 。