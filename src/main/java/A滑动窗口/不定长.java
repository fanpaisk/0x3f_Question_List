package A滑动窗口;

import java.util.*;

public class 不定长 {
//    力扣3无重复字符的最长子串
//            力扣713c乘积小于k的子数组数目
//    力扣825适龄的朋友
//            力扣904水果成篮
//    力扣930和相同的二元子数组
//            力扣1004最大连续1的个数
//    力扣1208尽可能使字符串相等
//            力扣1234替换子串得到平衡子数组
//    力扣1493删除一个元素后全为1的最长数组长度
//            力扣1658将x减到0的最小操作数
//    力扣1838最高频元素的出现次数
//            力扣2024考试的最大困扰度
//    力扣2302统计得分小于k的子数组数目
//            力扣2762不间断数组
//    力扣2779数组的最大美丽值
//            力扣2799统计完全子数组的个数
//    力扣2831找出最长等值子数组
//            力扣2904最短且字典序最小的美丽二进制值
//    力扣2958最多k个重复元素的最长数组长度
//            力扣3090每个字符最多出现两次的最长子串
//    力扣3634使数组维持平衡的最少移除数
public int lengthOfLongestSubstring(String s) {
    if (s == null || s.isEmpty()){
        return 0;
    }
    int left=0,right=0;
    int res=0;
    HashMap<Character, Integer> hashMap = new HashMap<>();
    while (right<s.length()) {
        if (hashMap.containsKey(s.charAt(right))) {
            hashMap.put(s.charAt(right), hashMap.get(s.charAt(right)) + 1);
        }else {
            hashMap.put(s.charAt(right), 1);
        }
        while (hashMap.get(s.charAt(right))>1) {
            char c = s.charAt(left);
            if (hashMap.get(c)==1) {
                hashMap.remove(c);
            }else {
                hashMap.put(c, hashMap.get(c) - 1);
            }
            left++;
        }
        res=Math.max(res,right-left+1);
        right++;
    }
    return res;
}
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int left = 0;
        int res=0;
        int m=1;
        for (int right = 0; right < nums.length; right++) {
            m*=nums[right];
            while (left<=right&&m >= k) {
                m/=nums[left];
                left++;
            }
            res += right - left+1;
        }
        return res;
    }
    public int numFriendRequests(int[] ages) {
        Arrays.sort(ages);
        int left = 0;
        int res = 0;
        int[] arr = new int[121];
        for (int age : ages) {
            arr[age]++;
        }
        for (int i = 0; i < ages.length; i++) {
            int count = arr[ages[i]];
            i+=count-1;
            while (left<i&&ages[left]*2<=ages[i]+14) {
                left++;
            }
            res+=(i-left)*count;
        }
        return res;
    }
    public int totalFruit(int[] fruits) {
        int left=0;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        int res=0;
        for (int i = 0; i < fruits.length; i++) {
            hashMap.put(fruits[i], hashMap.getOrDefault(fruits[i], 0) + 1);
            while (hashMap.size()>2){
                hashMap.put(fruits[left], hashMap.get(fruits[left]) - 1);
                if (hashMap.get(fruits[left]) == 0){
                    hashMap.remove(fruits[left]);
                }
                left++;
            }
            res=Math.max(res,i-left+1);
        }
        return res;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        int leftL=0,leftR=0;
        int res=0;
        int sumL=0,sumR=0;
        for(int i=0;i<nums.length;i++){
            sumL+=nums[i];
            sumR+=nums[i];
            while (sumL>goal){
                sumL-=nums[leftL];
                leftL++;
            }
            while (leftR<=i&&sumR==goal){
                sumR-=nums[leftR];
                leftR++;
            }
            res += leftR-leftL;
        }
        return res;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        int leftL=0,leftR=0;
        int sumL=0,sumR=0;
        int res=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2!=0){
                sumL++;
                sumR++;
            }
            while (leftL<=i&&sumL>=k+1){
                if (nums[leftL]%2!=0){
                    sumL--;
                }
                leftL++;
            }
            while (leftR<=i&&sumR>=k){
                if (nums[leftR]%2!=0){
                    sumR--;
                }
                leftR++;
            }
            res += leftR-leftL;
        }
        return res;
    }
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int zerocount = 0;
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zerocount++;
            }
            while (zerocount > k) {
                if (nums[left] == 0) {
                    zerocount--;
                }
                left++;
            }
            res = Math.max(res, i - left+1);
        }
        return res;
    }
    public int equalSubstring(String s, String t, int maxCost) {
        char[] charArray = s.toCharArray();
        char[] tCharArray = t.toCharArray();
        int res = 0;
        int cost = 0;
        int left = 0;
        for (int i = 0; i < charArray.length; i++) {
            char a = charArray[i];
            char b = tCharArray[i];
            int abs = Math.abs(a - b);
            cost += abs;
            if (cost > maxCost) {
                char lefta = charArray[left];
                char leftb = tCharArray[left];
                int abs1 = Math.abs(lefta - leftb);
                cost-=abs1;
                left++;
            }
            res=Math.max(res, i-left+1);
        }
        return res;
    }
    public static int balancedString(String s) {
        int[] out = new int[26];
        int left=0;
        int len = s.length();
        int res=len;
        for(int i=0;i<s.length();i++){
            out[s.charAt(i)-'A']++;
        }
        //4,16,17,22
        if (out[4]==len/4&&out[16]==len/4&&out[17]==len/4&&out[22]==len/4){
            return 0;
        }

        for(int i=0;i<len;i++){
            out[s.charAt(i)-'A']--;
            while (left<=i&&outMaxCount(out)<=len/4){
                res=Math.min(res,i-left+1);
                out[s.charAt(left)-'A']++;
                left++;
            }
        }
        return res;
    }
    public static int outMaxCount(int[] out){
        int max= Math.max(out[4], out[16]);
        int max1= Math.max(out[17], out[22]);
        return Math.max(max, max1);
    }
    public int longestSubarray(int[] nums) {
        int zeroindex=-1;
        int res=0;
        int left=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                res=i-left+1;
                continue;
            }
            if (zeroindex==-1){
                zeroindex=i;
                res=i-left+1;
                continue;
            }
            left=zeroindex+1;
            zeroindex=i;
            res=Math.max(res,i-left+1);
        }
        return res;
    }
    public int minOperations(int[] nums, int x) {
        int sum=0;
        for (int i = 0; i < nums.length; i++) {
            sum+=nums[i];
        }
        if (sum<x){
            return -1;
        }
        int target=sum-x;
        int s=0;
        int left=0;
        int res=0;
        for (int i = 0; i < nums.length; i++) {
            s+=nums[i];
            while(s>target){
                s-=nums[left];
                left++;
            }
            if(s==target){
                res=Math.max(res,i-left+1);
            }
        }
        if (res==0){
            return -1;
        }
        return nums.length-res;
    }
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - i];
            nums[nums.length - 1 - i] = temp;
        }
        int left=0;
        int res=0;
        for (int i = 0; i < nums.length; i++) {
            int high = nums[left];
            k-=high - nums[i];
            if(k<0){
                int cha = nums[left] - nums[left + 1];
                k+=(i-left)*cha;
                left++;
            }
            res=Math.max(res,i-left+1);
        }
        return res;
    }
    public long countSubarrays(int[] nums, long k) {
        int left = 0;
        long res = 0;
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            long len=i-left+1;
            sum+=nums[i];
            while (left<=i&&sum*len>=k){
                sum-=nums[left];
                left++;
                len=i-left+1;
            }
            res+=i-left+1;
        }
        return res;
    }
    public long continuousSubarrays(int[] nums) {
        int left = 0;
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            treeMap.put(nums[i], treeMap.getOrDefault(nums[i], 0) + 1);
            while (treeMap.lastKey()-treeMap.firstKey()>2){
                treeMap.put(nums[left], treeMap.get(nums[left]) - 1);
                if (treeMap.get(nums[left])==0){
                    treeMap.remove(nums[left]);
                }
                left++;
            }
            res += i - left + 1;
        }
        return res;
    }
    //3258. 统计满足 K 约束的子字符串数量 I
    public int countKConstraintSubstrings(String s, int k) {
        char[] charArray = s.toCharArray();
        int res = 0;
        int left = 0;
        int[] arr = new int[2];
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] =='0') {
                arr[0]++;
            }else {
                arr[1]++;
            }
            while (arr[0]>k&&arr[1]>k){
                char c = charArray[left];
                if (c == '0') {
                    arr[0]--;
                }else {
                    arr[1]--;
                }
                left++;
            }
            res += i - left + 1;
        }
        return res;
    }
    public int beautifulBouquet(int[] flowers, int cnt) {
        int res = 0;
        int left = 0;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < flowers.length; i++) {
            int flower = flowers[i];
            hashMap.put(flower, hashMap.getOrDefault(flower, 0) + 1);
            while (hashMap.get(flower)>cnt){
                int flowerLeft = flowers[left];
                hashMap.put(flowerLeft,hashMap.get(flowerLeft)-1);
                if (hashMap.get(flowerLeft)==0){
                    hashMap.remove(flowerLeft);
                }
                left++;
            }
            res += i - left + 1;
        }
        return res;
    }
    //    public long countSubarrays(int[] nums, int k) {
//        int left = 0;
//        TreeMap<Integer,Integer> treeMap = new TreeMap<>();
//        int j=1;
//        treeMap.put(nums[0],1);
//        while (j<nums.length&&treeMap.get(treeMap.lastKey())<k){
//            treeMap.put(nums[j],treeMap.getOrDefault(nums[j],0) + 1);
//            j++;
//        }
//        long res = 0;
//        for (int i = j-1; i < nums.length; i++) {
//            if (i!=j-1) {
//                treeMap.put(nums[i], treeMap.getOrDefault(nums[i], 0) + 1);
//            }
//            while (left<=i&&treeMap.get(treeMap.lastKey())>=k){
//                int leftNum = nums[left];
//                treeMap.put(leftNum,treeMap.get(leftNum)-1);
//                if (treeMap.get(leftNum)==0){
//                    treeMap.remove(leftNum);
//                }
//                left++;
//            }
//            res+=left;
//        }
//        return res;
//    }
    public long countSubarrays(int[] nums, int k) {

        int left = 0;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        long res = 0;
        Integer max=0;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        int j=1;
        hashMap.put(nums[0],1);
        while ((j<nums.length&& !hashMap.containsKey(max))||(j<nums.length&&hashMap.get(max)<k)){
            hashMap.put(nums[j],hashMap.getOrDefault(nums[j],0) + 1);
            j++;
        }
        for (int i = j-1; i < nums.length; i++) {
            if (i!=j-1) {
                hashMap.put(nums[i], hashMap.getOrDefault(nums[i], 0) + 1);
            }
            while (left<=i&&hashMap.get(max)>=k){
                int leftNum = nums[left];
                hashMap.put(leftNum,hashMap.get(leftNum)-1);
                if (hashMap.get(leftNum)==0){
                    hashMap.remove(leftNum);
                }
                left++;
            }
            res+=left;
        }
        return res;
    }
    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            while (nums[i]-k>nums[left]+k) {
                left++;
            }
            res = Math.max(res, i-left+1);
        }
        return res;
    }
    public int countCompleteSubarrays(int[] nums) {
        int left = 0;
        int res = 0;
        HashSet<Integer> hashSet = new HashSet<>();
        for (int num : nums) {
            hashSet.add(num);
        }
        int size = hashSet.size();
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            hashMap.put(nums[i],hashMap.getOrDefault(nums[i],0) + 1);
            while (hashMap.size()==size){
                hashMap.put(nums[left],hashMap.get(nums[left])-1);
                if (hashMap.get(nums[left])==0){
                    hashMap.remove(nums[left]);
                }
                left++;
            }
            res+=left;
        }
        return res;
    }
    public int longestEqualSubarray(List<Integer> nums, int k) {
        int left = 0;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        int res = 0;
        int maxkey=nums.get(0);
        for (int i = 0; i < nums.size(); i++) {
            Integer key= nums.get(i);
            hashMap.put(key, hashMap.getOrDefault(key, 0) + 1);
            Integer cur = hashMap.get(maxkey);
            maxkey=cur>hashMap.get(key)?maxkey:key;

            while (i-left+1-hashMap.get(maxkey)>k) {
                Integer leftnum = nums.get(left);
                Integer leftcount = hashMap.get(leftnum);
                hashMap.put(leftnum, leftcount-1);
                if (hashMap.get(leftnum)==0) {
                    hashMap.remove(leftnum);
                }
                left++;
            }
            Integer i1 = hashMap.get(maxkey);
            res = Math.max(res,i1);
        }
        return res;
    }
    public String shortestBeautifulSubstring(String s, int k) {
        char[] charArray = s.toCharArray();
        int left = 0;
        int count=0;
        int j=0;
        int l=0,r=0;
        while (j<charArray.length&&count<k) {
            if (charArray[j]=='1'){
                count++;
            }
            j++;
        }
        r=j-1;
        int res=r-l+1;
        if (count<k){
            return "";
        }
        while (!(count==k&&charArray[left]=='1')){
            if (charArray[left]=='1'){
                count--;
            }
            left++;
        }
        l=left;
        for (int i = j; i<charArray.length; i++){
            if (charArray[i]=='1'){
                count++;
            }
            while (!(count==k&&charArray[left]=='1')){
                if (charArray[left]=='1'){
                    count--;
                }
                left++;
            }
            if (res==i-left+1){
                String curstr = s.substring(left, i + 1);
                String resstr = s.substring(l, r + 1);
                if (curstr.compareTo(resstr) < 0){
                    l=left;
                    r=i;
                }
            }else if (res>i-left+1){
                res=i-left+1;
                l=left;
                r=i;
            }
        }
        return s.substring(l, r+1);
    }
    public int maxSubarrayLength(int[] nums, int k) {
        int left = 0;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            hashMap.put(nums[i], hashMap.getOrDefault(nums[i], 0) + 1);
            while (hashMap.get(nums[i]) > k) {
                hashMap.put(nums[left], hashMap.get(nums[left]) - 1);
                if (hashMap.get(nums[left]) == 0) {
                    hashMap.remove(nums[left]);
                }
                left++;
            }
            res = Math.max(res, i - left+1);
        }
        return res;
    }
    public int maximumLengthSubstring(String s) {
        int left=0;
        int[] arr = new int[26];
        int res=0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            arr[c - 'a']++;
            while (arr[c - 'a'] > 2) {
                char c1 = s.charAt(left);
                arr[c1 - 'a']--;
                left++;
            }
            res = Math.max(res, i - left + 1);
        }
        return res;
    }
    public int minRemoval(int[] nums, int k) {
        Arrays.sort(nums);
        int res=0;
        int left=0;
        for(int i=0;i<nums.length;i++){
            long num= (long) nums[left] *k;
            while (nums[i]>num){
                left++;
                num= (long) nums[left] *k;
            }
            res=Math.max(res,i-left+1);
        }
        return nums.length-res;
    }
}
