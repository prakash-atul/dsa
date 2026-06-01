package in.wily;

import java.util.Arrays;

public class LeetCodeDaily {
    static void main() {
        var lc = new LeetCodeDaily();
        var list = Utils.primitiveList();
        System.out.println(lc.minimumCost(list));
    }
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);

        int minSum = 0;
        int i = cost.length - 1;
        for(; i > 1; i -= 3)
            minSum += cost[i] + cost[i-1];

        while(i >= 0) minSum += cost[i--];

        return minSum;
    }
}
