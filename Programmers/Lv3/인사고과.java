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
/*
알고리즘 핵심
정렬 + 구현
1. a를 기준으로 내림차순으로 정렬하고, 같은 경우 b를 오름차순 정렬하여 순차적으로 인센티브를 받을 수 있는 여부를 결정한다.
2. a+b 값을 기준으로 내림차순 정렬하여 등수를 매긴다.
아래 테스트 결과를 보면, 시간 복잡도는 O(n)이지만, 2번의 정렬과 2번의 순차탐색으로 4n이기 때문에 시간이 많이 걸리는 것으로 보인다.
테스트 1 〉	통과 (1.50ms, 76.3MB)     테스트 2 〉	    통과 (1.79ms, 79.5MB)
테스트 3 〉	통과 (2.44ms, 80.3MB)     테스트 4 〉	    통과 (1.87ms, 77.8MB)
테스트 5 〉	통과 (1.37ms, 77.1MB)     테스트 6 〉	    통과 (1.77ms, 83.4MB)
테스트 7 〉	통과 (1.56ms, 75.6MB)     테스트 8 〉	    통과 (1.85ms, 80.5MB)
테스트 9 〉	통과 (2.12ms, 89.5MB)     테스트 10 〉    통과 (2.78ms, 90.2MB)
테스트 11 〉	통과 (2.42ms, 85.8MB)     테스트 12 〉    통과 (3.89ms, 82.7MB)
테스트 13 〉	통과 (4.90ms, 75.8MB)     테스트 14 〉    통과 (4.43ms, 79.8MB)
테스트 15 〉	통과 (10.23ms, 86.8MB)    테스트 16 〉    통과 (8.46ms, 84.9MB)
테스트 17 〉	통과 (11.58ms, 89.5MB)    테스트 18 〉    통과 (15.30ms, 96.7MB)
테스트 19 〉	통과 (45.00ms, 105MB)     테스트 20 〉    통과 (38.37ms, 104MB)
테스트 21 〉	통과 (18.57ms, 108MB)     테스트 22 〉    통과 (79.53ms, 124MB)
테스트 23 〉	통과 (99.35ms, 118MB)     테스트 24 〉    통과 (51.65ms, 119MB)
테스트 25 〉	통과 (43.31ms, 118MB)     테스트 26 〉    통과 (1.65ms, 83.6MB)
테스트 27 〉	통과 (1.56ms, 84.3MB)     테스트 28 〉    통과 (1.37ms, 83MB)

더 좋은 방법이 있는지 고민 해봐야겠다.
해결 : 기존 방법의 1번 과정을 수행한 후, 2번 과정을 수행하는 과정에서 2번 과정을 없애고, 1번 과정 도중에 순위를 결정한다.
이때, 순위 결정의 기준은 완호의 종합 점수를 기준으로 한다.
따라서, a+b를 기준으로 정렬, 순위 결정하는 순차 탐색이 없어지므로 O(2n)으로 줄일 수 있다.
a를 기준으로 내림차순 / b를 기준으로 오름차순하여 순차탐색 과정에서 b값의 최댓값을 항상 갱신하고 그 값보다 작은 경우는 인센티브를 받지
못하거나 같은 등수를 의미한다.
인센티브를 받을 수 있고, 객체의 종합 점수가 완호의 종합 점수와 비교하여 높다면 순위를 증가시킨다.
인센티브를 받을 수 없고, 객체가 완호의 객체라면 종료한다.
 */
public class 인사고과 {
    static void main() {
        int[][] scores = new int[][] {
                //{2,2},{1,4},{3,2},{3,2},{2,1}
                //{4, 6}, {9, 4}, {8, 6}, {6, 5}
                {1,2},{2,3}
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

        private Comparator<Scores> sorter_3 = new Comparator<Scores>() {
            @Override
            public int compare(Scores o1, Scores o2) {
                if(o2.a + o2.b == o1.a + o1.b) {
                    return (o1.a - o2.b) - (o2.a - o2.b);
                } else {
                    return (o2.a + o2.b) - (o1.a + o1.b);
                }
            }
        };

        public int solution(int[][] scores) {
            init_setting(scores);

            //performance_appraisal_wrong();
            //performance_appraisal();
            performance_appraisal_another();

            return ans;
        }

        /*
            //https://20240228.tistory.com/285 참고
            모든 사원의 순위를 결정하는 것이 아닌 완호의 종합점수를 기준으로 상대적인 순위를 결정하는 로직을 이용
            즉, 완호의 종합 점수를 기준으로 앞선 s1[i]의 종합 점수가 높다면 순위를 증가시킨다.
         */
        private void performance_appraisal_another() {
            Scores[] s1 = Arrays.stream(employees)
                    .sorted(sorter_1)
                    .toArray(Scores[]::new);

            int rank = 1;
            int std = wanho.a + wanho.b;
            int max_peer_point = -1;

            for(int i = 0; i < s1.length; i++) {
                boolean incentive = true;
                if(s1[i].b < max_peer_point) {
                    incentive = false;
                }

                if(s1[i] == wanho && !incentive) return;
                if(incentive && std < s1[i].a + s1[i].b) rank++;

                max_peer_point = Math.max(max_peer_point, s1[i].b);
            }

            ans = rank;
        }

        /*
            근무태도와 동료평가 점수를 합한 결과를 내림차순, 같을 경우 두 점수의 차가 작은 것을 오름차순으로 정렬하여
            첫번째 인덱스의 근무태도와 동료평가 점수를 기준으로 조건 여부를 검사하려고 하였으나 두 점수의 차가 작다고
            인센티브를 받을 수 있는 여부가 결정되지 않았다.
            ex) {5,5}, {7,3}, {4,3} 일때, {5,5}에는 {6,1}이 인센티브를 받지만 {7,3}에는 받지 못한다.
            O(2n) = 정렬 + 순위 결정의 로직으로 구현하려 하였으나, 임의의 사원은 자신보다 높은 합의 점수를 가진 사원을 찾아야 하므로
            추가적인 순차탐색이 필요하다고 생각한다.
         */
        private void performance_appraisal_wrong() {
            Scores[] s3 = Arrays.stream(employees)
                    .sorted(sorter_3)
                    .toArray(Scores[]::new);

            int rank = 0, cum = 1;
            int std = -1;
            int p_a = s3[0].a, p_b = s3[0].b;
            for(int i = 0; i < s3.length; i++) {
                if(s3[i].a < p_a && s3[i].b < p_b) {
                    continue;
                } else {
                    if(s3[i].a + s3[i].b == std) {
                        s3[i].rank = rank;
                        cum++;
                    } else {
                        s3[i].rank = rank + cum;
                        rank += cum;
                        cum = 1;
                    }
                }
                std = s3[i].a + s3[i].b;
            }

            ans = wanho.rank;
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

            int rank = 0, cum = 1;
            int std = -1;
            for(int i = 0; i < s2.length; i++) {
                if(s2[i].incentive) {
                    if(s2[i].a + s2[i].b == std) {
                        s2[i].rank = rank;
                        cum++;
                    } else {
                        s2[i].rank = rank + cum;
                        rank += cum;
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
