package Lv3;

import java.util.Arrays;

/*
가장 긴 팰린드롬
제출 내역
문제 설명
앞뒤를 뒤집어도 똑같은 문자열을 팰린드롬(palindrome)이라고 합니다.
문자열 s가 주어질 때, s의 부분문자열(Substring)중 가장 긴 팰린드롬의 길이를 return 하는 solution 함수를 완성해 주세요.

예를들면, 문자열 s가 "abcdcba"이면 7을 return하고 "abacde"이면 3을 return합니다.

제한사항
문자열 s의 길이 : 2,500 이하의 자연수
문자열 s는 알파벳 소문자로만 구성
입출력 예
s	answer
"abcdcba"	7
"abacde"	3
입출력 예 설명
입출력 예 #1
4번째자리 'd'를 기준으로 문자열 s 전체가 팰린드롬이 되므로 7을 return합니다.

입출력 예 #2
2번째자리 'b'를 기준으로 "aba"가 팰린드롬이 되므로 3을 return합니다.

※ 공지 - 2023년 8월 21일 테스트케이스가 추가되었습니다. 기존에 제출한 코드가 통과하지 못할 수도 있습니다.
 */
/*
알고리즘 핵심
구현 or Manacher's algorithm(마나커) 알고리즘
A. 구현
1. 주어진 문자열 s크기를 시작으로 낮추어가며 팰린드롬 문자열인지 검사하는 방법

B. 마나커 알고리즘
1. 팰린드롬의 특징을 이용하여 i번째 문자를 기준으로 양옆으로 가장 긴 팰린드롬 문자열의 반지름을 구한다.
2. j가 i번째 속하는 팰린드롬 문자열인지 여부를 확인하고, 중복되는 팰린드롬 검사를 생략하여 가장 긴 팰린드롬을 찾는다.
이때, 활용되는 알고리즘은 앞선 문자열에서 팰린드롬을 검사하고 다음 팰린드롬을 검사할 때 이전의 팰린드롬 길이를 이용하여 구하므로 동적 계획법이다.

 */
public class 가장_긴_팰린드롬 {
    static void main() {
        //String s = new String("abacde");
        //String s = new String("abcdcba");
        String s = new String("cabacabad");

        Solve task = new Solve();
        System.out.println(task.solution(s));
    }

    private static class Solve {
        private int ans;

        public int solution(String s) {
            init_setting(s);

            longest_palindrome(s);

            return ans;
        }

        private void longest_palindrome(String s) {
            int r = 0, c = 0;
            String ns = new_str(s);
            int[] P = new int[ns.length()];

            for(int i = 0; i < ns.length(); i++) {
                P[i] = r < i ? 0 : Math.min(P[2 * c - i], r - i);

                int li = i - P[i] - 1, ri = i + P[i] + 1;

                while(0 <= li && ri < ns.length() && ns.charAt(li) == ns.charAt(ri)) {
                    P[i]++;
                    li--;
                    ri++;
                }

                if(r < i + P[i]) {
                    r = i + P[i];
                    c = i;
                }
            }

            ans = Arrays.stream(P).max().getAsInt();
        }

        private String new_str(String s) {
            StringBuilder sb = new StringBuilder("#");

            for(int i = 0; i < s.length(); i++) {
                sb.append(s.charAt(i)).append("#");
            }

            return sb.toString();
        }

        /*
        // Efficient Test #1 - 36.91ms, #2 - 0.07ms
        private void longest_palindrome(String s) {
            int l = s.length();

            while(ans == 0) {
                for(int i = 0; i + l <= s.length(); i++) {
                    if(check_palindrome(i,l,s)) {
                        ans = l;
                        break;
                    }
                }
                l--;
            }
        }

        private boolean check_palindrome(int l, int size, String s) {
            int li = l, ri = l + size - 1;
            boolean flag = true;

            while(li <= ri && flag) {
                flag = s.charAt(li++) == s.charAt(ri--);
            }

            return flag;
        }*/

        /*
        // substring, reverse 사용으로 인한 시간초과
        private void longest_palindrome(String s) {
            int l = s.length();

            while(ans == 0) {
                for(int i = 0; i + l <= s.length(); i++) {
                    if(check_palindrome(s.substring(i,i + l))) {
                        ans = l;
                        break;
                    }
                }
                l--;
            }
        }

        private boolean check_palindrome(String s) {
            String ls, rs;

            ls = s.substring(0, s.length() / 2);
            rs = new StringBuilder(s.substring(s.length() / 2 + s.length() % 2)).reverse().toString();

            return ls.equals(rs);
        }*/

        private void init_setting(String s) {
            ans = 0;
        }
    }
}
