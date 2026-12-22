package Lv3;

import java.util.Arrays;
import java.util.Comparator;

/*
인사고과
제출 내역
문제 설명
완호네 회사는 연말마다 1년 간의 인사고과에 따라 인센티브를 지급합니다. 각 사원마다 근무 태도 점수와 동료 평가 점수가 기록되어 있는데 만약 어떤 사원이 다른 임의의 사원보다 두 점수가 모두 낮은 경우가 한 번이라도 있다면 그 사원은 인센티브를 받지 못합니다. 그렇지 않은 사원들에 대해서는 두 점수의 합이 높은 순으로 석차를 내어 석차에 따라 인센티브가 차등 지급됩니다. 이때, 두 점수의 합이 동일한 사원들은 동석차이며, 동석차의 수만큼 다음 석차는 건너 뜁니다. 예를 들어 점수의 합이 가장 큰 사원이 2명이라면 1등이 2명이고 2등 없이 다음 석차는 3등부터입니다.

각 사원의 근무 태도 점수와 동료 평가 점수 목록 scores이 주어졌을 때, 완호의 석차를 return 하도록 solution 함수를 완성해주세요.

제한 사항
1 ≤ scores의 길이 ≤ 100,000
scores의 각 행은 한 사원의 근무 태도 점수와 동료 평가 점수를 나타내며 [a, b] 형태입니다.
scores[0]은 완호의 점수입니다.
0 ≤ a, b ≤ 100,000
완호가 인센티브를 받지 못하는 경우 -1을 return 합니다.
입출력 예
scores	result
[[2,2],[1,4],[3,2],[3,2],[2,1]]	4
입출력 예 설명
5 번째 사원은 3 번째 또는 4 번째 사원보다 근무 태도 점수와 동료 평가 점수가 모두 낮기 때문에 인센티브를 받을 수 없습니다. 2 번째 사원, 3 번째 사원, 4 번째 사원은 두 점수의 합이 5 점으로 최고점이므로 1 등입니다. 1 등이 세 명이므로 2 등과 3 등은 없고 1 번째 사원인 완호는 두 점수의 합이 4 점으로 4 등입니다.

※ 공지 - 2024년 11월 4일 테스트케이스가 추가되었습니다. 기존에 제출한 코드가 통과하지 못할 수도 있습니다.
 */
public class 인사고과 {
    static void main() {
        int[][] scores = new int[][] {
                {2,2},{1,4},{3,2},{3,2},{2,1}  
        };

        Solve task = new Solve();
        System.out.println(task.solution(scores));
    }

    private static class Solve {
        private class Scores {
            int a,b,rank;
            boolean incentive;

            public Scores(int a, int b, int rank, boolean incentive) {
                this.a = a;
                this.b = b;
                this.rank = rank;
                this.incentive = incentive;
            }
        }
        private int ans;
        private Scores wanho;
        private Scores[] employees;

        private Comparator<Scores> sorter_1 = new Comparator<Scores>() {
            @Override
            public int compare(Scores o1, Scores o2) {
               if(o1.a == o2.a) {
                   return o1.b - o2.b;
               }
               return o2.a - o1.a;
            }
        };
        private Comparator<Scores> sorter_2 = new Comparator<Scores>() {
            @Override
            public int compare(Scores o1, Scores o2) {
                return (o2.a + o2.b) - (o1.a + o1.b);
            }
        };

        public int solution(int[][] scores) {
            init_setting(scores);

            performance_appraisal();

            return ans;
        }

        private void performance_appraisal() {
            Scores[] s1 = Arrays.stream(employees)
                    .sorted(sorter_1)
                    .toArray(Scores[]::new);

            int peer_max_point = -1;

            for(Scores s : s1) {
                if(peer_max_point > s.b) {
                    s.incentive = false;
                } else {
                    s.incentive = true;
                }

                peer_max_point = Math.max(peer_max_point, s.b);
            }

            Scores[] s2 = Arrays.stream(s1)
                    .sorted(sorter_2)
                    .toArray(Scores[]::new);

            int rank = 1, cum = 1;
            int std = 0;
            for(int i = 0; i < s2.length; i++) {
                if(s2[i].incentive) {
                    if(s2[i].a + s2[i].b == std) {
                        s2[i].rank = rank;
                        cum++;
                    } else {
                        s2[i].rank = rank + cum;
                        cum = 1;
                    }
                    std = s2[i].a + s2[i].b;
                }
            }

            ans = wanho.rank;
        }

        private void init_setting(int[][] scores) {
            ans = -1;

            employees = new Scores[scores.length];

            for(int i = 0; i < scores.length; i++) {
                employees[i] = new Scores(scores[i][0], scores[i][1], -1, false);
            }

            wanho = employees[0];
        }
    }
}
