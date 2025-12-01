package M二叉树;


public class 自顶向下dfs即先序遍历 {
    //TODO 自顶向下(递)和自底向上(归) 其中归是我以前常用常认为的递归手段 而递则是类似从上往下传参以获得结果
    // 我认为归更好用 更有递归的味道 即注重 1方法意思 2递归关系 3结束条件

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    int res = 0;

    public int maxAncestorDiff(TreeNode root) {
        dfs(root, root.val, root.val);
        return res;
    }

    public void dfs(TreeNode root, int max, int min) {
        if (root == null) {
            return;
        }
        max = Math.max(max, root.val);
        min = Math.min(min, root.val);
        res = Math.max(res, max - min);
        dfs(root.left, max, min);
        dfs(root.right, max, min);
    }

    int depth;
    int val;
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if (depth - 1 == 0) {
            TreeNode treeNode = new TreeNode(val);
            treeNode.left = root;
            return treeNode;
        }
        this.depth = depth;
        this.val = val;
        dfs(root, 1);
        return root;
    }

    public void dfs(TreeNode root, int curDeep) {
        if (root == null) {
            return;
        }
        if (curDeep == depth - 1) {
            TreeNode treeNode = new TreeNode(val);
            treeNode.left = root.left;
            root.left = treeNode;
            TreeNode treeNode1 = new TreeNode(val);
            treeNode1.right = root.right;
            root.right = treeNode1;
        }
        dfs(root.left, curDeep + 1);
        dfs(root.right, curDeep + 1);
    }
}
//623. 在二叉树中增加一行
//中等
//相关标签
//premium lock icon
//相关企业
//给定一个二叉树的根 root 和两个整数 val 和 depth ，在给定的深度 depth 处添加一个值为 val 的节点行。
//
//注意，根节点 root 位于深度 1 。
//
//加法规则如下:
//
//给定整数 depth，对于深度为 depth - 1 的每个非空树节点 cur ，创建两个值为 val 的树节点作为 cur 的左子树根和右子树根。
//cur 原来的左子树应该是新的左子树根的左子树。
//cur 原来的右子树应该是新的右子树根的右子树。
//如果 depth == 1 意味着 depth - 1 根本没有深度，那么创建一个树节点，值 val 作为整个原始树的新根，而原始树就是新根的左子树。