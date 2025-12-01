package E前缀和;

public class 一维前缀和 {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] s = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            s[i+1]=s[i]^arr[i];
        }
        int[] res = new int[queries.length];
        for (int i = 0; i <queries.length ; i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            res[i]=s[end+1]^s[start];
        }
        return res;
    }
}
//1310. 子数组异或查询
//        中等
//相关标签
//premium lock icon
//        相关企业
//提示
//有一个正整数数组 arr，现给你一个对应的查询数组 queries，其中 queries[i] = [Li, Ri]。
//
//对于每个查询 i，请你计算从 Li 到 Ri 的 XOR 值（即 arr[Li] xor arr[Li+1] xor ... xor arr[Ri]）作为本次查询的结果。
//
//并返回一个包含给定查询 queries 所有结果的数组。
//
//
//
//示例 1：
//
//输入：arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
//输出：[2,7,14,8]
//解释：
//数组中元素的二进制表示形式是：
//        1 = 0001
//        3 = 0011
//        4 = 0100
//        8 = 1000
//查询的 XOR 值为：
//        [0,1] = 1 xor 3 = 2
//        [1,2] = 3 xor 4 = 7
//        [0,3] = 1 xor 3 xor 4 xor 8 = 14
//        [3,3] = 8
