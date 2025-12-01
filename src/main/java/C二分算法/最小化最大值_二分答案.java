package C二分算法;

public class 最小化最大值_二分答案 {
    public boolean check(int mid,int[]nums,int k){
        int res=1;
        int sum=0;
        int l=-1;
        while (l<nums.length){
            while (l<nums.length-1&&sum+nums[l+1]<=mid){
                if (nums[l+1]>mid){
                    return false;
                }
                sum+=nums[l+1];
                l++;
            }
            sum=0;
            res++;
            l++;
        }
        return res<=k;
    }
    public boolean check1(int mid,int[]nums,int k){
        int res=0;
        for (int i=0;i<nums.length;i++){
            int ceil = (int) Math.ceil((double) nums[i] / mid);
            res+=ceil;
        }
        return res<=k;
    }
    public int splitArray(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        int l=sum/k-1,r=sum+1;
        while (l+1<r){
            int mid=l+(r-l)/2;
            if(check1(mid,nums,k)){
                r=mid;
            }else {
                l=mid;
            }
        }
        return r;
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int max=0;
        for (int i = 0; i < quantities.length; i++) {
            if (max<quantities[i]) {
                max=quantities[i];
            }
        }
        int l=0,r=max+1;
        while (l+1<r){
            int mid=l+(r-l)/2;
            if(check(mid,quantities,n)){
                r=mid;
            }else {
                l=mid;
            }
        }
        return r;
    }
}
//410. 分割数组的最大值
//        困难
//相关标签
//premium lock icon
//        相关企业
//给定一个非负整数数组 nums 和一个整数 k ，你需要将这个数组分成 k 个非空的连续子数组，使得这 k 个子数组各自和的最大值 最小。
//
//返回分割后最小的和的最大值。
//
//子数组 是数组中连续的部份。
//
//
//
//示例 1：
//
//输入：nums = [7,2,5,10,8], k = 2
//输出：18
//解释：
//一共有四种方法将 nums 分割为 2 个子数组。
//其中最好的方式是将其分为 [7,2,5] 和 [10,8] 。
//因为此时这两个子数组各自的和的最大值为18，在所有情况中最小。2064. 分配给商店的最多商品的最小值
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数 n ，表示有 n 间零售商店。总共有 m 种商品，每种商品的数目用一个下标从 0 开始的整数数组 quantities 表示，其中 quantities[i] 表示第 i 种商品的数目。
//
//你需要将 所有商品 分配到零售商店，并遵守这些规则：
//
//一间商店 至多 只能有 一种商品 ，但一间商店拥有的商品数目可以为 任意 件。
//分配后，每间商店都会被分配一定数目的商品（可能为 0 件）。用 x 表示所有商店中分配商品数目的最大值，你希望 x 越小越好。也就是说，你想 最小化 分配给任意商店商品数目的 最大值 。
//请你返回最小的可能的 x 。
//
//
//
//示例 1：
//
//输入：n = 6, quantities = [11,6]
//输出：3
//解释： 一种最优方案为：
//- 11 件种类为 0 的商品被分配到前 4 间商店，分配数目分别为：2，3，3，3 。
//- 6 件种类为 1 的商品被分配到另外 2 间商店，分配数目分别为：3，3 。
//分配给所有商店的最大商品数目为 max(2, 3, 3, 3, 3, 3) = 3 。