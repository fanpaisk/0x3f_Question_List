package B双指针;

import java.util.*;


public class 三指针 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> lists = new ArrayList<>();
        Arrays.sort(nums);
        int len = nums.length;
        for (int i = 0; i < len - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] + nums[len - 1] + nums[len - 2] < 0) {
                continue;
            }
            if (nums[i] + nums[i + 1] + nums[i + 2] > 0) {
                break;
            }
            int r = len - 1;
            int l = i + 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    lists.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                }
            }
        }
        return lists;
    }

    public int threeSumClosest(int[] nums, int target) {
        int res = Integer.MAX_VALUE;
        Arrays.sort(nums);
        int len = nums.length;
        for (int i = 0; i < len - 2; i++) {
//            if (i > 0 && nums[i] == nums[i - 1]) {continue;}
            if (nums[i] + nums[len - 1] + nums[len - 2] < target) {
                if (Math.abs(res - target) > Math.abs(nums[i] + nums[len - 1] + nums[len - 2] - target)) {
                    res = nums[i] + nums[len - 1] + nums[len - 2];
                }
                continue;
            }
            if (nums[i] + nums[i + 1] + nums[i + 2] > target) {
                if (Math.abs(res - target) > Math.abs(nums[i] + nums[i + 1] + nums[i + 2] - target)) {
                    res = nums[i] + nums[i + 1] + nums[i + 2];
                }
                break;
            }
            int r = len - 1;
            int l = i + 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (Math.abs(res - target) >= Math.abs(sum - target)) {
                    res = sum;
                }
                if (sum > target) {
                    r--;
                } else if (sum < target) {
                    l++;
                } else {
                    res = target;
                    break;
                }
            }
        }
        return res;
    }

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int len = nums.length;
        List<List<Integer>> lists = new ArrayList<>();
        for (int i = 0; i < len - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] + nums[len - 1] + nums[len - 2] + nums[len - 3] < target) {
                continue;
            }
            if (nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > target) {
                break;
            }
            int curTar = target - nums[i];
            threeSum(nums, i + 1, curTar, lists);
        }
        return lists;
    }

    public static List<List<Integer>> threeSum(int[] nums, int start, int curTar, List<List<Integer>> lists) {
        int len = nums.length;
        for (int i = start; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if (nums[i] + nums[len - 1] + nums[len - 2] < curTar) {
                continue;
            }
            if (nums[i] + nums[i + 1] + nums[i + 2] > curTar) {
                break;
            }
            int r = nums.length - 1;
            int l = i + 1;
            while (l < r) {
                long sum = nums[i] + nums[l] + nums[r];
                if (sum > curTar) {
                    r--;
                } else if (sum < curTar) {
                    l++;
                } else {
                    lists.add(Arrays.asList(nums[start - 1], nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                }
            }
        }
        return lists;
    }

    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int res = 0;
        for (int i = nums.length - 1; i >= 2; i--) {
            if (nums[i - 1] + nums[i - 2] <= nums[i]) {
                continue;
            }
            int l = 0;
            int r = i - 1;
            while (l < r) {
                if (nums[l] + nums[r] <= nums[i]) {
                    l++;
                } else {
                    res += r - l;
                }
            }
        }
        return res;
    }

    public int numTriplets(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int res = 0;
        for (int i = 0; i < nums1.length; i++) {
            int l = 0;
            int r = nums2.length - 1;
            while (l < r) {
                if ((long) nums2[l] * nums2[r] < (long) nums1[i] * nums1[i]) {
                    l++;
                } else if ((long) nums2[l] * nums2[r] > (long) nums1[i] * nums1[i]) {
                    r--;
                } else {
                    if (nums2[l] == nums2[r]) {
                        int count = r - l + 1;
                        res += (count * (count - 1)) / 2;
                        break;
                    } else {
                        int lCount = 1, rCount = 1;
                        while (l + 1 < r && nums2[l] == nums2[l + 1]) {
                            lCount++;
                            l++;
                        }
                        while (r - 1 > l && nums2[r] == nums2[r - 1]) {
                            rCount++;
                            r--;
                        }
                        res += lCount * rCount;
                        l++;
                        r--;
                    }
                }
            }
        }
        for (int i = 0; i < nums2.length; i++) {
            int l = 0;
            int r = nums1.length - 1;
            while (l < r) {
                if ((long) nums1[l] * nums1[r] < (long) nums2[i] * nums2[i]) {
                    l++;
                } else if ((long) nums1[l] * nums1[r] > (long) nums2[i] * nums2[i]) {
                    r--;
                } else {
                    if (nums1[l] == nums1[r]) {
                        int count = r - l + 1;
                        res += (count * (count - 1)) / 2;
                        break;
                    } else {
                        int lCount = 1, rCount = 1;
                        while (l + 1 < r && nums1[l] == nums1[l + 1]) {
                            lCount++;
                            l++;
                        }
                        while (r - 1 > l && nums1[r] == nums1[r - 1]) {
                            rCount++;
                            r--;
                        }
                        res += lCount * rCount;
                        l++;
                        r--;
                    }
                }
            }
        }
        return res;
    }

    //    public int threeSumMulti(int[] arr, int target) {
//        HashMap<Integer, Integer> hashMap = new HashMap<>();
//        HashSet<Integer> hashSet = new HashSet<>();
//        for (int row : arr) {
//            hashSet.add(row);
//            hashMap.put(row, hashMap.getOrDefault(row, 0) + 1);
//        }
//        int[] ints = new int[hashSet.size()];
//        int index = 0;
//        for (Integer i : hashSet) {
//            ints[index++] = i;
//        }
//        Arrays.sort(ints);
//        List<List<Integer>> lists = threeSum(ints);
//        int res = 0;
//        for (List<Integer> list : lists) {
//            Integer a = hashMap.get(list.get(0));
//            Integer b = hashMap.get(list.get(1));
//            Integer c = hashMap.get(list.get(2));
//            res+=a*b*c;
//        }
//        return res;
//    }
//    public List<List<Integer>> threeSum(int[] nums) {
//        List<List<Integer>> lists = new ArrayList<>();
//        Arrays.sort(nums);
//        int len = nums.length;
//        for (int i = 0; i < len - 2; i++) {
//            if (i > 0 && nums[i] == nums[i - 1]) {
//                continue;
//            }
//            if (nums[i] + nums[len - 1] + nums[len - 2] < 0) {
//                continue;
//            }
//            if (nums[i] + nums[i + 1] + nums[i + 2] > 0) {
//                break;
//            }
//            int r = len - 1;
//            int l = i + 1;
//            while (l < r) {
//                int sum = nums[i] + nums[l] + nums[r];
//                if (sum > 0) {
//                    r--;
//                } else if (sum < 0) {
//                    l++;
//                } else {
//                    lists.add(Arrays.asList(nums[i], nums[l], nums[r]));
//                    l++;
//                    r--;
//                    while (l < r && nums[l] == nums[l - 1]) l++;
//                    while (l < r && nums[r] == nums[r + 1]) r--;
//                }
//            }
//        }
//        return lists;
//    }

    public int threeSumMulti(int[] nums, int target) {
        long res = 0;
        Arrays.sort(nums);
        int len = nums.length;
        for (int i = 0; i < len - 2; i++) {
            if ((long)nums[i] + nums[len - 1] + nums[len - 2] < target) {
                continue;
            }
            if ((long)nums[i] + nums[i + 1] + nums[i + 2] > target) {
                break;
            }
            int r = len - 1;
            int l = i + 1;
            while (l < r) {
                long sum = (long)nums[i] + nums[l] + nums[r];
                if (sum > target) {
                    r--;
                } else if (sum < target) {
                    l++;
                } else {
                    if (nums[l] == nums[r]) {
                        int count = r - l + 1;
                        res += ((long) count * (count - 1)) / 2;
                        res %= 1000000007;
                        break;
                    } else {
                        int lCount = 1, rCount = 1;
                        while (l + 1 < r && nums[l] == nums[l + 1]) {
                            lCount++;
                            l++;
                        }
                        while (r - 1 > l && nums[r] == nums[r - 1]) {
                            rCount++;
                            r--;
                        }
                        res += (long) lCount * rCount;
                        res %= 1000000007;
                        l++;
                        r--;
                    }
                }
            }
        }
        return (int) (res%1000000007);
    }
}
//15. 三数之和
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个整数数组 nums ，判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != k ，同时还满足 nums[i] + nums[j] + nums[k] == 0 。请你返回所有和为 0 且不重复的三元组。
//
//注意：答案中不可以包含重复的三元组。
//
//
//
//
//
//示例 1：
//
//输入：nums = [-1,0,1,2,-1,-4]
//输出：[[-1,-1,2],[-1,0,1]]
//解释：
//nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
//nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
//nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
//不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
//注意，输出的顺序和三元组的顺序并不重要。
//示例 2：16. 最接近的三数之和
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个长度为 n 的整数数组 nums 和 一个目标值 target。请你从 nums 中选出三个整数，使它们的和与 target 最接近。
//
//返回这三个数的和。
//
//假定每组输入只存在恰好一个解。
//
//
//
//示例 1：
//
//输入：nums = [-1,2,1,-4], target = 1
//输出：2
//解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2)。
//示例 2：
//
//输入：nums = [0,0,0], target = 1
//输出：0
//解释：与 target 最接近的和是 0（0 + 0 + 0 = 0）。
//18. 四数之和
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个由 n 个整数组成的数组 nums ，和一个目标值 target 。请你找出并返回满足下述全部条件且不重复的四元组 [nums[a], nums[b], nums[c], nums[d]] （若两个四元组元素一一对应，则认为两个四元组重复）：
//
//0 <= a, b, c, d < n
//a、b、c 和 d 互不相同
//nums[a] + nums[b] + nums[c] + nums[d] == target
//你可以按 任意顺序 返回答案 。
//
//
//
//示例 1：
//
//输入：nums = [1,0,-1,0,-2,2], target = 0
//输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
//示例 2：
//
//输入：nums = [2,2,2,2,2], target = 8
//输出：[[2,2,2,2]]
//
//
//提示：
//
//1 <= nums.length <= 200
//-109 <= nums[i] <= 109
//-109 <= target <= 109611. 有效三角形的个数
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个包含非负整数的数组 nums ，返回其中可以组成三角形三条边的三元组个数。
//
//
//
//示例 1:
//
//输入: nums = [2,2,3,4]
//输出: 3
//解释:有效的组合是:
//2,3,4 (使用第一个 2)
//2,3,4 (使用第二个 2)
//2,2,3
//示例 2:
//
//输入: nums = [4,2,3,4]
//输出: 4
//1577. 数的平方等于两数乘积的方法数
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你两个整数数组 nums1 和 nums2 ，请你返回根据以下规则形成的三元组的数目（类型 1 和类型 2 ）：
//
//类型 1：三元组 (i, j, k) ，如果 nums1[i]2 == nums2[j] * nums2[k] 其中 0 <= i < nums1.length 且 0 <= j < k < nums2.length
//类型 2：三元组 (i, j, k) ，如果 nums2[i]2 == nums1[j] * nums1[k] 其中 0 <= i < nums2.length 且 0 <= j < k < nums1.length
//
//
//示例 1：
//
//输入：nums1 = [7,4], nums2 = [5,2,8,9]
//输出：1
//解释：类型 1：(1,1,2), nums1[1]^2 = nums2[1] * nums2[2] (4^2 = 2 * 8)923. 三数之和的多种可能
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个整数数组 arr ，以及一个整数 target 作为目标值，返回满足 i < j < k 且 arr[i] + arr[j] + arr[k] == target 的元组 i, j, k 的数量。
//
//由于结果会非常大，请返回 109 + 7 的模。
//
//
//
//示例 1：
//
//输入：arr = [1,1,2,2,3,3,4,4,5,5], target = 8
//输出：20
//解释：
//按值枚举(arr[i], arr[j], arr[k])：
//(1, 2, 5) 出现 8 次；
//(1, 3, 4) 出现 8 次；
//(2, 2, 4) 出现 2 次；
//(2, 3, 3) 出现 2 次。