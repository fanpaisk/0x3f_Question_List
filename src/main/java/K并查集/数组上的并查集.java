package K并查集;

public class 数组上的并查集 {
    public int findLatestStep(int[] arr, int m) {
        int endTime=-1;
        int endFa=-1;
        UnionFind unionFind = new UnionFind(arr.length);
        int[] ints = new int[arr.length];
        for(int i=0;i<arr.length;i++) {
            int index=arr[i]-1;
            ints[index]=1;
            if (index>0&&ints[index]==ints[index-1]) {
                unionFind.union(index,index-1);
            }
            if (index<arr.length-1&&ints[index]==ints[index+1]) {
                unionFind.union(index,index+1);
            }
            if (unionFind.getSize(index)==m){
                endTime=i;
                endFa=unionFind.find(index);
            }else if(endFa!=-1&&unionFind.find(index)!= unionFind.find(endFa)){
                endTime=i;
            }
        }
        return endTime;
    }
}
//1562. 查找大小为 M 的最新分组
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个数组 arr ，该数组表示一个从 1 到 n 的数字排列。有一个长度为 n 的二进制字符串，该字符串上的所有位最初都设置为 0 。
//
//在从 1 到 n 的每个步骤 i 中（假设二进制字符串和 arr 都是从 1 开始索引的情况下），二进制字符串上位于位置 arr[i] 的位将会设为 1 。
//
//给你一个整数 m ，请你找出二进制字符串上存在长度为 m 的一组 1 的最后步骤。一组 1 是一个连续的、由 1 组成的子串，且左右两边不再有可以延伸的 1 。
//
//返回存在长度 恰好 为 m 的 一组 1  的最后步骤。如果不存在这样的步骤，请返回 -1 。