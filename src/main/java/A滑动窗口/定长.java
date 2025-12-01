package A滑动窗口;
import java.util.*;

public class 定长 {
//            力扣567字符串的排列
//    力扣1052爱生气的书店老板
//            力扣1423可获得的最大点数
//    力扣1461检查一个字符串是否包含所有长度为k的二进制子串
//            力扣2090半径为k的子数组平均值
//    力扣2461长度为k子数组中最大和
//            力扣2653滑动子数组的美丽值
//    力扣2841几乎唯一子数组的最大值
//            力扣3652按策略买卖股票的最佳时机
    public List<Integer> findAnagrams(String s, String p) {
        int[] answer = new int[26];
        for (int i = 0; i < p.length(); i++) {
            answer[p.charAt(i)-'a']++;
        }
        int[] arr = new int[26];
        List<Integer> resList = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i)-'a']++;
            if (i<p.length()-1){
                continue;
            }
            if (Arrays.equals(arr, answer)){
                resList.add(i-p.length()+1);
            }
            arr[s.charAt(i-p.length()+1)-'a']--;
        }
        return resList;
    }
    public boolean checkInclusion(String s1, String s2) {
        int[] ints = new int[26];
        int[] arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            ints[s1.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            arr[s2.charAt(i) - 'a']++;
            if (i<s1.length()-1){
                continue;
            }
            if (Arrays.equals(ints, arr)) {
                return true;
            }
            arr[s2.charAt(i-s1.length()+1) - 'a']--;
        }
        return false;
    }
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int sum = 0;
        int max = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                sum += customers[i];
            }
        }
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i]==1){
                sum += customers[i];
            }
            if (i<minutes-1){
                continue;
            }
            max = Math.max(max,sum);
            if (grumpy[i-minutes+1]==1){
                sum-=customers[i-minutes+1];
            }
        }
        return max;
    }
    public int maxScore(int[] cardPoints, int k) {
        int len = cardPoints.length-k;
        int min = Integer.MAX_VALUE;
        int sum = 0;
        int s=0;
        for (int i = 0; i < cardPoints.length; i++) {
            sum += cardPoints[i];
            s+=cardPoints[i];
            if (i<len-1){
                continue;
            }
            min = Math.min(min, sum);
            sum-=cardPoints[i-len+1];
        }
        return s-min;
    }
    public boolean hasAllCodes(String s, int k) {
        int target=(int) Math.pow(2,k);
        HashSet<String> hashSet = new HashSet<>();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            stringBuilder.append(s.charAt(i));
            if (i<k-1){
                continue;
            }
            hashSet.add(stringBuilder.toString());
            stringBuilder.deleteCharAt(0);
        }
        return hashSet.size()==target;
    }
    public int[] getAverages(int[] nums, int k) {
        int s=0;
        int[] arr = new int[nums.length];
        Arrays.fill(arr,-1);
        for(int i=0;i<arr.length;i++){
            s+=nums[i];
            if (i<2*k){
                continue;
            }
            arr[i-k]=s/(2*k+1);
            s-=nums[i-2*k];
        }
        return arr;
    }
    public long maximumSubarraySum(int[] nums, int k) {
        long sum = 0;
        long max = 0;
        HashMap<Integer, List<Integer>> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (hashMap.containsKey(nums[i])) {
                hashMap.get(nums[i]).add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                hashMap.put(nums[i], list);
            }
            if (i < k - 1) {
                continue;
            }
            if (hashMap.size() == k) {
                max = Math.max(max, sum);
            }
            sum -= nums[i-k+1];
            hashMap.get(nums[i-k+1]).remove((Integer) (i-k+1));
            if (hashMap.get(nums[i-k+1]).isEmpty()) {
                hashMap.remove(nums[i-k+1]);
            }
        }
        return max;
    }
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int sum = 0;
        int[] arr = new int[nums.length-k+1];
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (i<k-1){
                continue;
            }
            int i1 = quickSelect(nums, i - k + 1, i, x);
            arr[i-k+1]= Math.min(i1, 0);
            sum -= nums[i-k+1];
        }
        return arr;
    }

    private static int quickSelect(int[] nums, int left, int right, int kIndex) {
        if (left == right) {
            return nums[left];
        }
        Random rand = new Random();
        // 随机选择 pivot 索引
        int pivotIndex = left + rand.nextInt(right - left + 1);

        // 分区操作，返回 pivot 最终位置
        pivotIndex = partition(nums, left, right, pivotIndex);

        if (pivotIndex == kIndex) {
            return nums[pivotIndex];
        } else if (pivotIndex < kIndex) {
            // 第 k 小在右半部分
            return quickSelect(nums, pivotIndex + 1, right, kIndex);
        } else {
            // 第 k 小在左半部分
            return quickSelect(nums, left, pivotIndex - 1, kIndex);
        }
    }

    // 分区函数：将小于 pivot 的放左边，大于的放右边
    private static int partition(int[] nums, int left, int right, int pivotIndex) {
        int pivotValue = nums[pivotIndex];

        // 将 pivot 换到末尾
        swap(nums, pivotIndex, right);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            if (nums[i] < pivotValue) {
                swap(nums, i, storeIndex);
                storeIndex++;
            }
        }

        // 将 pivot 换到最终位置
        swap(nums, storeIndex, right);
        return storeIndex;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public long maxSum(List<Integer> nums, int m, int k) {
        long sum = 0;
        long max = 0;
        HashMap<Integer, List<Integer>> hashMap = new HashMap<>();
        for (int i = 0; i < nums.size(); i++) {
            sum += nums.get(i);
            if (hashMap.containsKey(nums.get(i))) {
                hashMap.get(nums.get(i)).add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                hashMap.put(nums.get(i), list);
            }
            if (i < k - 1) {
                continue;
            }
            if (hashMap.size() >= m) {
                max = Math.max(max, sum);
            }
            sum -= nums.get(i - k + 1);
            hashMap.get(nums.get(i - k + 1)).remove((Integer) (i-k+1));
            if (hashMap.get(nums.get(i - k + 1)).isEmpty()) {
                hashMap.remove(nums.get(i - k + 1));
            }
        }
        return max;
    }
    public long maxProfit(int[] prices, int[] strategy, int k) {
        int len=k/2;
        int sum=0;
        int max=0;
        for(int i=0;i<prices.length;i++){
            sum+=prices[i]*strategy[i];
        }
        for(int i=0;i<len;i++){
            sum+=prices[i]*strategy[i]*-1;
        }
        for(int i=len,c=0;c<len;c++,i++){
            if (strategy[i]==-1){
                sum+=prices[i]*2;
            }
            if (strategy[i]==0){
                sum+=prices[i];
            }
        }
        sum+=prices[0]*strategy[0];
        for (int i=k;i<prices.length;i++){
            if (strategy[i]==-1){
                sum+=prices[i]*2;
            }
            if (strategy[i]==0){
                sum+=prices[i];
            }
            max=Math.max(max,sum);
            sum+=prices[i-k+1]*strategy[i-k+1];
        }
        return max;
    }
}
//438. 找到字符串中所有字母异位词
//        中等
//相关标签
//premium lock icon
//        相关企业
//给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
//
//
//
//示例 1:
//
//输入: s = "cbaebabacd", p = "abc"
//输出: [0,6]
//解释:
//起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
//起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
//示例 2:
//
//输入: s = "abab", p = "ab"
//输出: [0,1,2]
//解释:
//起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
//起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
//起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。