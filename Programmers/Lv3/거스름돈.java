package Lv3;

import java.util.Arrays;

/*
거스름돈
제출 내역
문제 설명
Finn은 편의점에서 야간 아르바이트를 하고 있습니다. 야간에 손님이 너무 없어 심심한 Finn은 손님들께 거스름돈을 n 원을 줄 때 방법의 경우의 수를 구하기로 하였습니다.

예를 들어서 손님께 5원을 거슬러 줘야 하고 1원, 2원, 5원이 있다면 다음과 같이 4가지 방법으로 5원을 거슬러 줄 수 있습니다.

1원을 5개 사용해서 거슬러 준다.
1원을 3개 사용하고, 2원을 1개 사용해서 거슬러 준다.
1원을 1개 사용하고, 2원을 2개 사용해서 거슬러 준다.
5원을 1개 사용해서 거슬러 준다.
거슬러 줘야 하는 금액 n과 Finn이 현재 보유하고 있는 돈의 종류 money가 매개변수로 주어질 때, Finn이 n 원을 거슬러 줄 방법의 수를 return 하도록 solution 함수를 완성해 주세요.

제한 사항
n은 100,000 이하의 자연수입니다.
화폐 단위는 100종류 이하입니다.
모든 화폐는 무한하게 있다고 가정합니다.
정답이 커질 수 있으니, 1,000,000,007로 나눈 나머지를 return 해주세요.
입출력 예
n	money	result
5	[1,2,5]	4
입출력 예 설명
입출력 예 #1
문제의 예시와 같습니다.
 */
/*
알고리즘 핵심
dp
1. 중복되는 거스름돈을 제외하기 위해 거스르는 화폐를 선택하여 경우의 수를 갱신해야 한다.
2. 각 거스름 화폐를 기준으로 시작하여 n원까지 사용되는 모든 경우를 구하므로 다음과 같은 점화식을 구할 수 있다.
dp[m] += dp[m - cur_change] (m <= n, m++)
3. 앞선 점화식을 바탕으로 거스름돈 화폐를 순차적으로 순환하고, 선택된 거스름 화폐로 가능한 경우를 순차적으로 갱신하여 중복없는 경우의 수를 구할 수 있다.

top-down 방식을 이용하여 중복없는 경우의 수를 동적 계획법으로 구하였으나 1차원 dp로는 올바른 경우의 수를 구할 수 없었다.
그 이유는 재귀를 통한 dp는 i원이 만들어지는 경우가 순차적으로 거스름 화폐가 사용된 경우가 아닌고 섞여있기 때문에 갱신된 값이 올바르지 못하다.
따라서, top-down 방식의 재귀는 dp를 2차원으로 만들어 사용한 화폐와 거슬러지고 남은 금액을 각각 정보로 사용해야 한다.
그렇지만 정답 체크 시, 효율성 테스트에서 시간초과가 발생하였다.

이를 통해 top-down, bottom-up 방식은 순환하는 방식 자체가 틀리다는 것을 알게되었다.
*/
public class 거스름돈 {
    static void main() {
        int n = 5;
        int[] money = new int[] {
                //1,2,3,4
                //4,3,2,1
                //5,2,1
                1,2,5
                //3,2,1
                //1,2,3
        };

        //11111,1112,122,5
        //5,221,

        Solve task = new Solve();
        System.out.println(task.solution(n,money));
    }

    private static class Solve {
        private final int MOK = 1_000_000_007;
        private int ans;
        private int[] dp;
        private int[][] dp2;

        public int solution(int n, int[] money) {
            init_setting(n,money);

            ans = check_change_bottom_up(n,money,dp);

            //System.out.println(check_change_top_down(0,n,money,dp2));
            //System.out.println(check_change_origin(0,n,money));

            return ans;
        }

        private int check_change_bottom_up(int n, int[] money, int[] dp) {
            for(int cur : money) {
                for(int next_cur = cur; next_cur <= n; next_cur++) {
                    dp[next_cur] += dp[next_cur - cur]; // cur원만 써서 next_cur을 만드는 경우의 수
                    dp[next_cur] %= MOK;
                }
            }

            return (int) dp[n];
        }

        /*
            dp[s][n] = 화폐 s번 부터 끝까지만 사용해서 n원을 만들 수 있는 경우의 수
            Wrong Solve : Efficient Test Time out (recursive + 2-dimension)
         */
        private int check_change_top_down(int s, int n, int[] money, int[][] dp) {
            if (n == 0) return 1;
            if (dp[s][n] != -1) return dp[s][n];

            long r = 0;
            for (int i = s; i < money.length; i++) {
                if (n - money[i] >= 0) {
                    // i부터 다시 시작 → 같은 화폐 재사용 가능, 이전 화폐로는 돌아가지 않음 (순서 중복 방지)
                    r += check_change_top_down(i, n - money[i], money, dp);
                    r %= MOK;
                }
            }

            return dp[s][n] = (int) r;
        }

        // Correct Solve but, Efficient Test Time out => DP
        private int check_change_origin(int s, int n, int[] money) {
            if(n == 0) return 1;

            long r = 0;
            for(int i = s; i < money.length; i++) {
                r += n - money[i] >= 0 ? check_change_origin(i,n-money[i],money) : 0;
                r %= MOK;
            }

            return (int) r;
        }

        private void init_setting(int n, int[] money) {
            ans = 0;

            dp = new int[n + 1];
            Arrays.fill(dp, -1);

            //bottom_up
            dp[0] = 1;

            dp2 = new int[money.length][n + 1];
            for(int[] r : dp2) Arrays.fill(r, -1);
        }
    }
}
