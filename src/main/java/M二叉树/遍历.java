package M二叉树;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
//TODO 二叉树和链表，绝大多数都可以用遍历做
public class 遍历 {
//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//        TreeNode() {}
//        TreeNode(int val) { this.val = val; }
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }
    List<Integer> list1=new ArrayList<>();
    List<Integer> list2=new ArrayList<>();
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        dfs(root1,list1);
        dfs(root2,list2);
        if(list1.size()!=list2.size()){
            return false;
        }
        for(int i=0;i<list1.size();i++){
            if(!list1.get(i).equals(list2.get(i))){
                return false;
            }
        }
        return true;
    }
    public void dfs(TreeNode root,List<Integer> list){
        if(root==null){
            return;
        }
        if(root.left==null&&root.right==null){
            list.add(root.val);
            return;
        }
        dfs(root.left,list);
        dfs(root.right,list);
    }
//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//        TreeNode(int x) { val = x; }
//    }
    public int numColor(TreeNode root) {
        HashSet<Integer> hashSet = new HashSet<>();
        dfs(root,hashSet);
        return hashSet.size();
    }
    public void dfs(TreeNode root,HashSet<Integer> hashSet){
        if (root==null){
            return;
        }
        hashSet.add(root.val);
        dfs(root.left,hashSet);
        dfs(root.right,hashSet);
    }
//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//        TreeNode() {}
//        TreeNode(int val) { this.val = val; }
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }
    public int sumOfLeftLeaves(TreeNode root) {
        int sum=0;
        dfs(root,false,sum);
        return sum;
    }
    public void dfs(TreeNode root,boolean isLeft,int sum){
        if (root==null){
            return;
        }
        if (root.left==null&&root.right==null&&isLeft){
            sum+=root.val;
        }
        dfs(root.left,true,sum);
        dfs(root.right,false,sum);
    }
//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//        TreeNode() {}
//        TreeNode(int val) { this.val = val; }
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }
    List<Integer> res=new ArrayList<>();
    public int sumNumbers(TreeNode root) {
        dfs(root,0);
        int sum=0;
        for(int i=0;i<res.size();i++){
            sum+=res.get(i);
        }
        return sum;
    }
//    public void dfs(TreeNode root ,int sum){
//        if(root==null){
//            return;
//        }
//        if(root.left==null&&root.right==null){
//            sum=sum*10+root.val;
//            res.add(sum);
//        }
//        dfs(root.left,sum*10+root.val);
//        dfs(root.right,sum*10+root.val);
//    }
//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//        TreeNode() {}
//        TreeNode(int val) { this.val = val; }
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }
    int re;
    public int goodNodes(TreeNode root) {
        dfs(root,Integer.MIN_VALUE);
        return re;
    }
//    public void  dfs(TreeNode root,int preMax){
//        if (root==null){
//            return;
//        }
//        if (root.val>=preMax){
//            preMax=root.val;
//            re++;
//        }
//        dfs(root.left,preMax);
//        dfs(root.right,preMax);
//    }
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
//    int rs;
//    public int pseudoPalindromicPaths (TreeNode root) {
//        dfs(root,0);
//        return rs;
//    }
//    public void dfs(TreeNode root,int sum){
//        if (root==null){
//            return;
//        }
//        if (root.left==null&&root.right==null){
//            sum=sum*10+root.val;
//            int[] ints = new int[11];
//            while (sum>0){
//                int cur= Math.toIntExact(sum % 10);
//                ints[cur]++;
//                sum=sum/10;
//            }
//            int count=0;
//            for(int i=0;i<ints.length;i++){
//                if(ints[i]%2!=0){
//                    count++;
//                }
//            }
//            if (count<=1){
//                rs++;
//            }
//        }
//        dfs(root.left,sum*10+root.val);
//        dfs(root.right,sum*10+root.val);
//    }
    //TODO 一开始想的是一个sum 用sum*10+node.val记录所有数字出现次数，结果溢出。
    //TODO 改后sum只有十位每一位记录数字出现奇偶性1奇0偶即可。
    //TODO 改后
    int rs;
    public int pseudoPalindromicPaths (TreeNode root) {
        dfs(root,0);
        return rs;
    }
    public void dfs(TreeNode root,int sum){
        if (root==null){
            return;
        }
        sum^=(1<<root.val);
        if (root.left==null&&root.right==null){
           if (sum==0||(sum&(sum-1))==0){
               re++;
           }
        }
        dfs(root.left,sum);
        dfs(root.right,sum);
    }
}
//872. 叶子相似的树
//        尝试过
//简单
//        相关标签
//premium lock icon
//        相关企业
//请考虑一棵二叉树上所有的叶子，这些叶子的值按从左到右的顺序排列形成一个 叶值序列 。
//
//
//
//举个例子，如上图所示，给定一棵叶值序列为 (6, 7, 4, 9, 8) 的树。
//
//如果有两棵二叉树的叶值序列是相同，那么我们就认为它们是 叶相似 的。
//
//如果给定的两个根结点分别为 root1 和 root2 的树是叶相似的，则返回 true；否则返回 false 。
//LCP 44. 开幕式焰火
//简单
//相关标签
//premium lock icon
//相关企业
//「力扣挑战赛」开幕式开始了，空中绽放了一颗二叉树形的巨型焰火。 给定一棵二叉树 root 代表焰火，节点值表示巨型焰火这一位置的颜色种类。请帮小扣计算巨型焰火有多少种不同的颜色。
//404. 左叶子之和
//简单
//相关标签
//premium lock icon
//相关企业
//给定二叉树的根节点 root ，返回所有左叶子之和。
//129. 求根节点到叶节点数字之和
//中等
//相关标签
//premium lock icon
//相关企业
//给你一个二叉树的根节点 root ，树中每个节点都存放有一个 0 到 9 之间的数字。
//每条从根节点到叶节点的路径都代表一个数字：
//
//例如，从根节点到叶节点的路径 1 -> 2 -> 3 表示数字 123 。
//计算从根节点到叶节点生成的 所有数字之和 。
//
//叶节点 是指没有子节点的节点。
//1448. 统计二叉树中好节点的数目
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一棵根为 root 的二叉树，请你返回二叉树中好节点的数目。
//
//「好节点」X 定义为：从根到该节点 X 所经过的节点中，没有任何节点的值大于 X 的值。
//1457. 二叉树中的伪回文路径
//        中等
//        相关标签
//        premium lock icon
//        相关企业
//        提示
//        给你一棵二叉树，每个节点的值为 1 到 9 。我们称二叉树中的一条路径是 「伪回文」的，当它满足：路径经过的所有节点值的排列中，存在一个回文序列。
//
//        请你返回从根到叶子节点的所有路径中 伪回文 路径的数目。