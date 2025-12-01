package B双指针;
import java.util.List;
public class 双序列双指针 {
    //TODO 判断子序列
    /*
    要判断字符串 r 是否是字符串 l 的子序列（subsequence），可以使用经典的 双指针法。
     */
    public int appendCharacters(String s, String t) {
        char[] charArrayS = s.toCharArray();
        char[] charArrayT = t.toCharArray();
        int l=0,r=0;
        while (l<charArrayS.length && r<charArrayT.length){
            if (charArrayS[l]==charArrayT[r]){
                r++;
            }
            l++;
        }
        return t.length()-r;
    }
    public boolean canChange(String start, String target) {
        int l=0,r=0;
        char[] charArrayL = start.toCharArray();
        char[] charArrayR = target.toCharArray();
        while(l<charArrayL.length && r<charArrayR.length){
            while (l<charArrayL.length&&charArrayL[l]=='_'){
                l++;
            }
            while (r<charArrayR.length&&charArrayR[r]=='_'){
                r++;
            }
            if (l==charArrayL.length && r==charArrayR.length){
                return true;
            }else if (l==charArrayL.length){
                return false;
            }else if (r==charArrayR.length){
                return false;
            }
            if(charArrayL[l]!=charArrayR[r]){
                return false;
            }else if(charArrayL[l]=='L'){
                if(l<r){
                    return false;
                }
                l++;
                r++;
            }else if(charArrayL[l]=='R'){
                if (l>r) {
                    return false;
                }
                l++;
                r++;
            }
        }
        return true;
    }
    public String findLongestWord(String s, List<String> dictionary) {
        String[] strings = new String[dictionary.size()];
        for (int i = 0; i < dictionary.size(); i++) {
            strings[i] =dictionary.get(i) ;
        }
        int res=0;
        String resString="";
        for (int i = 0; i < strings.length; i++) {
            String b = strings[i];
            if (helper(s,b)) {
                if (b.length() > res) {
                    res=b.length();
                    resString=b;
                }else if (b.length()==res){
                    if (resString.compareTo(b)>0){
                        resString=b;
                    }
                }
            }
        }
        return resString;
    }
    public boolean helper(String s, String b) {
        //求b是s的子序列
        char[] charArrayL = s.toCharArray();
        char[] charArrayR = b.toCharArray();
        int l=0;
        for (int r=0;r<charArrayR.length;r++){
            while (l<charArrayL.length&&charArrayL[l]!=charArrayR[r]){
                l++;
            }
            if (l==charArrayL.length){
                return false;
            }
        }
        return true;
    }
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int slow=-1;
        int res=0;
        for (int fast=0;fast<nums.length;fast++){
            if (nums[fast]>right){
                slow=fast;
            }
            if (nums[fast]>=left){
                res+=fast-slow;
            }
        }
        return res;
    }
}
//2337. 移动片段得到字符串
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你两个字符串 start 和 target ，长度均为 n 。每个字符串 仅 由字符 'L'、'R' 和 '_' 组成，其中：
//
//字符 'L' 和 'R' 表示片段，其中片段 'L' 只有在其左侧直接存在一个 空位 时才能向 左 移动，而片段 'R' 只有在其右侧直接存在一个 空位 时才能向 右 移动。
//字符 '_' 表示可以被 任意 'L' 或 'R' 片段占据的空位。
//如果在移动字符串 start 中的片段任意次之后可以得到字符串 target ，返回 true ；否则，返回 false 。
//
//
//
//示例 1：
//
//输入：start = "_L__R__R_", target = "L______RR"
//输出：true
//解释：可以从字符串 start 获得 target ，需要进行下面的移动：
//        - 将第一个片段向左移动一步，字符串现在变为 "L___R__R_" 。
//        - 将最后一个片段向右移动一步，字符串现在变为 "L___R___R" 。
//        - 将第二个片段向右移动三步，字符串现在变为 "L______RR" 。
//可以从字符串 start 得到 target ，所以返回 true 。524. 通过删除字母匹配到字典里最长单词
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个字符串 s 和一个字符串数组 dictionary ，找出并返回 dictionary 中最长的字符串，该字符串可以通过删除 s 中的某些字符得到。
//
//如果答案不止一个，返回长度最长且字母序最小的字符串。如果答案不存在，则返回空字符串。
//
//
//
//示例 1：
//
//输入：s = "abpcplea", dictionary = ["ale","apple","monkey","plea"]
//输出："apple"
//示例 2：
//
//输入：s = "abpcplea", dictionary = ["a","b","c"]
//输出："a"2486. 追加字符以获得子序列
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个仅由小写英文字母组成的字符串 s 和 t 。
//
//现在需要通过向 s 末尾追加字符的方式使 t 变成 s 的一个 子序列 ，返回需要追加的最少字符数。
//
//子序列是一个可以由其他字符串删除部分（或不删除）字符但不改变剩下字符顺序得到的字符串。
//
//
//
//示例 1：
//
//输入：s = "coaching", t = "coding"
//输出：4
//解释：向 s 末尾追加字符串 "ding" ，s = "coachingding" 。
//现在，t 是 s ("coachingding") 的一个子序列。
//可以证明向 s 末尾追加任何 3 个字符都无法使 t 成为 s 的一个子序列。
//示例 2：
//
//输入：s = "abcde", t = "a"
//输出：0
//解释：t 已经是 s ("abcde") 的一个子序列。
//示例 3：
//
//输入：s = "z", t = "abcde"
//输出：5
//解释：向 s 末尾追加字符串 "abcde" ，s = "zabcde" 。
//现在，t 是 s ("zabcde") 的一个子序列。
//可以证明向 s 末尾追加任何 4 个字符都无法使 t 成为 s 的一个子序列。795. 区间子数组个数
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个整数数组 nums 和两个整数：left 及 right 。找出 nums 中连续、非空且其中最大元素在范围 [left, right] 内的子数组，并返回满足条件的子数组的个数。
//
//生成的测试用例保证结果符合 32-bit 整数范围。
//
//
//
//示例 1：
//
//输入：nums = [2,1,4,3], left = 2, right = 3
//输出：3
//解释：满足条件的三个子数组：[2], [2, 1], [3]
//示例 2：
//
//输入：nums = [2,9,2,5,6], left = 2, right = 8
//输出：7