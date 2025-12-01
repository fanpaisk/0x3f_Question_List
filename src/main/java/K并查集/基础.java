package K并查集;

import java.util.*;

public class 基础 {
    public int[] findRedundantConnection(int[][] edges) {
        UnionFind unionFind = new UnionFind(edges.length);
        for (int i = 0; i < edges.length; i++) {
            int node1 = edges[i][0];
            int node2 = edges[i][1];
            if (unionFind.find(node1) != unionFind.find(node2)) {
                unionFind.union(node1, node2);
            } else {
                return edges[i];
            }
        }
        return edges[0];
    }

    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        int m = properties[0].length;
        Set<Integer>[] sets = new HashSet[n];
        Arrays.setAll(sets, i -> new HashSet<>(m));
        for (int i = 0; i < n; i++) {
            for (int x : properties[i]) {
                sets[i].add(x);
            }
        }

        UnionFind u = new UnionFind(n);
        for (int i = 0; i < n; i++) {
            Set<Integer> a = sets[i];
            for (int j = 0; j < i; j++) {
                int cnt = 0;
                for (int x : sets[j]) {
                    if (a.contains(x)) {
                        cnt++;
                    }
                }
                if (cnt >= k) {
                    u.union(i, j);
                }
            }
        }
        return u.count;
    }

    public boolean equationsPossible(String[] equations) {
        UnionFind unionFind = new UnionFind(26);
        for (int i = 0; i < equations.length; i++) {
            char c = equations[i].charAt(1);
            if (c != '!') {
                unionFind.union(equations[i].charAt(0) - 'a', equations[i].charAt(3) - 'a');
            }
        }
        for (int i = 0; i < equations.length; i++) {
            char c = equations[i].charAt(1);
            if (c == '!' && unionFind.isSame(equations[i].charAt(0) - 'a', equations[i].charAt(3) - 'a')) {
                return false;
            }
        }
        return true;
    }

    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        UnionFind unionFind = new UnionFind(n);
        int left = 0;
        for (int right = 0; right < n; right++) {
            while (nums[right] - nums[left] > maxDiff) {
                left++;
            }
            if (right > left) {
                unionFind.union(right, right - 1);
            }
        }
        boolean[] res = new boolean[n];
        for (int k = 0; k < queries.length; k++) {
            int node1 = queries[k][0];
            int node2 = queries[k][1];
            res[k] = unionFind.isSame(node1, node2);
        }
        return res;
    }
}

class UnionFind {
    int[] fa;
    int[] size;
    int count;
    public UnionFind(int n) {
        fa = new int[n];
        size = new int[n];
        count = n;
        for (int i = 0; i < n; i++) {
            fa[i] = i;
            size[i] = 1;
        }
    }
    //TODO 最重要的两个方法
    //TODO 查元(元素所在集)
    public int find(int i) {
        if (fa[i] != i) {
            fa[i] = find(fa[i]);
        }
        return fa[i];
    }
    //TODO 合并
    public boolean union(int from, int to) {
        int From = find(from);
        int To = find(to);
        if (From == To) {
            return false;
        }
        fa[From] = To;
        size[To] += size[From];
        count--;
        return true;
    }
    public boolean isSame(int i, int j) {
        return find(i) == find(j);
    }
    public int getSize(int i) {
        return size[find(i)];
    }
}

//TODO 并查集plus 多了获取 x 所在集合的所有成员
class UnionFindPlus {
    public int[] fa;
    public int[] size;
    //TODO count == members的size
    public Map<Integer, HashSet<Integer>> members; // 每个根节点对应的成员列表
    public UnionFindPlus(int n) {
        fa = new int[n];
        size = new int[n];
        members = new HashMap<>();
        for (int i = 0; i < n; i++) {
            fa[i] = i;
            size[i] = 1;
            members.put(i, new HashSet<>());
            members.get(i).add(i); // 初始时自己是自己的成员
        }
    }
    public int find(int x) {
        if (fa[x] != x) {
            fa[x] = find(fa[x]); // 路径压缩
        }
        return fa[x];
    }
    public void union(int from, int to) {
        int From = find(from);
        int To = find(to);
        if (From == To) return;
        // 按秩合并，小树合并到大树上
        if (getSize(find(From)) < getSize(find(To))) {
            fa[From] = To;
            // 把 from 的成员全部加到 to 中
            members.get(To).addAll(members.get(From));
            members.remove(From); // 清理
            size[To] += size[From];
        } else {
            fa[To] = From;
            members.get(From).addAll(members.get(To));
            members.remove(To);
            size[From] += size[To];
        }
    }
    // 💥 关键方法：获取 x 所在集合的所有成员
    public Set<Integer> getMembers(int x) {
        int root = find(x);
        return members.get(root);
    }
    public int getSize(int i) {
        return size[find(i)];
    }
}
//684. 冗余连接
//        中等
//相关标签
//premium lock icon
//        相关企业
//树可以看成是一个连通且 无环 的 无向 图。
//
//给定一个图，该图从一棵 n 个节点 (节点值 1～n) 的树中添加一条边后获得。添加的边的两个不同顶点编号在 1 到 n 中间，且这条附加的边不属于树中已存在的边。图的信息记录于长度为 n 的二维数组 edges ，edges[i] = [ai, bi] 表示图中在 ai 和 bi 之间存在一条边。
//
//请找出一条可以删去的边，删除后可使得剩余部分是一个有着 n 个节点的树。如果有多个答案，则返回数组 edges 中最后出现的那个。990. 等式方程的可满足性
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个由表示变量之间关系的字符串方程组成的数组，每个字符串方程 equations[i] 的长度为 4，并采用两种不同的形式之一："a==b" 或 "a!=b"。在这里，a 和 b 是小写字母（不一定不同），表示单字母变量名。
//
//只有当可以将整数分配给变量名，以便满足所有给定的方程时才返回 true，否则返回 false。3532. 针对图的路径存在性查询 I
//中等
//相关标签
//premium lock icon
//相关企业
//提示
//给你一个整数 n，表示图中的节点数量，这些节点按从 0 到 n - 1 编号。
//
//同时给你一个长度为 n 的整数数组 nums，该数组按 非递减 顺序排序，以及一个整数 maxDiff。
//
//如果满足 |nums[i] - nums[j]| <= maxDiff（即 nums[i] 和 nums[j] 的 绝对差 至多为 maxDiff），则节点 i 和节点 j 之间存在一条 无向边 。
//
//此外，给你一个二维整数数组 queries。对于每个 queries[i] = [ui, vi]，需要判断节点 ui 和 vi 之间是否存在路径。
//
//返回一个布尔数组 answer，其中 answer[i] 等于 true 表示在第 i 个查询中节点 ui 和 vi 之间存在路径，否则为 false。