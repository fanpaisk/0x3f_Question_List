package I堆;

import java.util.HashMap;
import java.util.PriorityQueue;

public class 重排元素 {
    public String strWithout3a3b(int a, int b) {
        StringBuilder str = new StringBuilder();
        while (b != 0&&a != 0) {
            if (a>b){
                str.append("aab");
                a-=2;
                b--;
            }else if (a<b){
                str.append("bba");
                b-=2;
                a--;
            }else {
                str.append("ab");
                b--;
                a--;
            }
        }
        for (int i = 0; i<a; i++) {
            str.append("a");
        }
        for (int i = 0; i<b; i++) {
            str.append("b");
        }
        return str.toString();
    }
    public String reorganizeString(String s) {
        HashMap<Character, Integer> hashMap = new HashMap<>();
        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>((a, b) -> (b[1]-a[1]));
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            hashMap.put( c,hashMap.getOrDefault(c,0)+1);
        }
        for (Character o : hashMap.keySet()) {
            priorityQueue.offer(new int[]{o-'a',hashMap.get(o)});
        }
        StringBuilder stringBuilder = new StringBuilder();
        int count = priorityQueue.peek()[1];
        if (count*2>s.length()+1) {
            return "";
        }
        int l=0;
        char[] ans = new char[s.length()];
        while (!priorityQueue.isEmpty()) {
            int[] arr = priorityQueue.poll();
            int c = arr[0];
            int d = arr[1];
            while (--d>0){
                ans[l]= (char) (c+'a');
                l+=2;
                if (l>=s.length()){
                    l=1;
                }
            }
        }
        return new String(ans);
    }
}
//984. 不含 AAA 或 BBB 的字符串
//        中等
//相关标签
//premium lock icon
//        相关企业
//给定两个整数 a 和 b ，返回 任意 字符串 s ，要求满足：
//
//s 的长度为 a + b，且正好包含 a 个 'a' 字母与 b 个 'b' 字母；
//子串 'aaa' 没有出现在 s 中；
//子串 'bbb' 没有出现在 s 中。767. 重构字符串
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给定一个字符串 s ，检查是否能重新排布其中的字母，使得两相邻的字符不同。
//
//返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。