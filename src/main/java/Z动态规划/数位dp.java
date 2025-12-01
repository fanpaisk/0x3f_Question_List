package Z动态规划;

public class 数位dp {
    // 主函数：计算 [0, n] 中不含数字 4 的数的个数
    public static long countWithout4(long n) {
        if (n < 0) return 0;
        String s = String.valueOf(n);
        int len = s.length();
        // memo[pos][tight][started]
        Long[][][] memo = new Long[len][2][2];
        return dfs(0, true, false, s, memo);
    }

    /**
     * 16     * 数位 DP 递归函数
     * 17     * @param pos     当前处理到第几位（从高位开始）
     * 18     * @param tight   是否受上限约束（前面是否和 n 完全一致）
     * 19     * @param started 是否已经开始（用于跳过前导零）
     * 20     * @param s       上限 n 的字符串形式
     * 21     * @param memo    记忆化数组
     * 22     * @return        从当前状态出发，能构造的合法数字个数
     * 23
     */
    private static long dfs(int pos, boolean tight, boolean started,
                            String s, Long[][][] memo) {
        // 递归终止：所有位都处理完了
        if (pos == s.length()) {
            // 如果已经开始（至少有一位非零），算一个合法数字
            // 注意：0 也算一个数字（当 started=false 时，表示全是前导零 → 就是 0）
            return started ? 1 : 1; // 这里把 0 也算进去
            // 如果你不希望算 0，可改为 return started ? 1 : 0;
        }

        // 记忆化：避免重复计算
        int ti = tight ? 1 : 0;
        int st = started ? 1 : 0;
        if (memo[pos][ti][st] != null) {
            return memo[pos][ti][st];
        }

        // 当前位最多能选多少？
        int limit = tight ? s.charAt(pos) - '0' : 9;

        long count = 0;
        for (int digit = 0; digit <= limit; digit++) {
            boolean newTight = tight && (digit == limit);
            boolean newStarted = started || (digit != 0);

            // 跳过数字 4（但如果还没开始且 digit=0，是前导零，不算）
            if (digit == 4 && newStarted) {
                continue; // 不合法，跳过
            }

            count += dfs(pos + 1, newTight, newStarted, s, memo);
        }

        memo[pos][ti][st] = count;
        return count;
    }
}
