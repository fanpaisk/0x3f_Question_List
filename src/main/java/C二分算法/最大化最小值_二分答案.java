package C二分算法;

import java.util.Arrays;

public class 最大化最小值_二分答案 {
    public boolean check(int mid,int[] nums,int d){
        long cur=nums[0];
        for(int i=0;i<nums.length-1;i++){
            if (cur+mid>(long)nums[i+1]+d){
                return false;
            }else {
                cur= Math.max(cur + mid, nums[i + 1]);
            }
        }
        return true;
    }
    public int maxPossibleScore(int[] start, int d) {
        Arrays.sort(start);
        int minNub=Integer.MAX_VALUE;
        for(int i=0;i<start.length-1;i++){
            int nub = start[i + 1] - start[i];
            if(nub<minNub){
                minNub=nub;
            }
        }
        int l=minNub<=d?0:minNub-d;
        l=l-1;
        long r=start[start.length-1]+d-start[0]+1;
        while (l+1<r){
            int mid = (int) (l+(r-l)/2);
            if(check(mid,start,d)){
                l=mid;
            }else {
                r=mid;
            }
        }
        return l;
    }
}
//3281. 范围内整数的最大得分
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数数组 start 和一个整数 d，代表 n 个区间 [start[i], start[i] + d]。
//
//你需要选择 n 个整数，其中第 i 个整数必须属于第 i 个区间。所选整数的 得分 定义为所选整数两两之间的 最小 绝对差。
//
//返回所选整数的 最大可能得分 。
//
//
//
//示例 1：
//
//输入： start = [6,0,3], d = 2
//
//输出： 4
//
//解释：
//
//可以选择整数 8, 0 和 4 获得最大可能得分，得分为 min(|8 - 0|, |8 - 4|, |0 - 4|)，等于 4。