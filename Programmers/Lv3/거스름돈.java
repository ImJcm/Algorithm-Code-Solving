package Lv3;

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
public class 거스름돈 {
    static void main() {
        int n = 5;
        int[] money = new int[] {
                //5,2,1
                1,2,5
                //1,2,3
        };

        Solve task = new Solve();
        System.out.println(task.solution(n,money));
    }

    private static class Solve {
        private final int MOK = 1_000_000_007;
        private int ans;
        private int[] dp;

        public int solution(int n, int[] money) {
            init_setting(n,money);

            ans = check_change(0,n,money);

            return ans;
        }

        private int check_change(int s, int n, int[] money) {
            if(n == 0) return 1;
            if(s == money.length) return 0;

            //if(dp[n] != 0) return dp[n];

            for(int i = s; i < money.length; i++) {
                if(n - money[i] >= 0) {
                    dp[n] += n - money[i] >= 0 ? check_change(i,n - money[i], money) % MOK : 0;
                    //dp[n] += 1;
                    //check_change(n - money[i], money);
                }
                //1111,112,121,211,22
                //11111, 122, 1112, 5
                // 5, 221, 2111, 11111
            }

            return dp[n];
        }

        private void init_setting(int n, int[] money) {
            ans = 0;

            dp = new int[n + 1];

            /*for(int i = 0; i < money.length; i++) {
                dp[money[i]] = 1;
            }*/
        }
    }
}
