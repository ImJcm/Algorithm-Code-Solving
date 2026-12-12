package Lv2;

import java.util.LinkedList;
import java.util.Queue;

/*
지게차와 크레인
제출 내역
문제 설명
A 회사의 물류창고에는 알파벳 대문자로 종류를 구분하는 컨테이너가 세로로 n 줄, 가로로 m줄 총 n x m개 놓여 있습니다. 특정 종류 컨테이너의 출고 요청이 들어올 때마다 지게차로 창고에서 접근이 가능한 해당 종류의 컨테이너를 모두 꺼냅니다. 접근이 가능한 컨테이너란 4면 중 적어도 1면이 창고 외부와 연결된 컨테이너를 말합니다.

최근 이 물류 창고에서 창고 외부와 연결되지 않은 컨테이너도 꺼낼 수 있도록 크레인을 도입했습니다. 크레인을 사용하면 요청된 종류의 모든 컨테이너를 꺼냅니다.

물류창고-1-1.drawio.png

위 그림처럼 세로로 4줄, 가로로 5줄이 놓인 창고를 예로 들어보겠습니다. 이때 "A", "BB", "A" 순서대로 해당 종류의 컨테이너 출고 요청이 들어왔다고 가정하겠습니다. “A”처럼 알파벳 하나로만 출고 요청이 들어올 경우 지게차를 사용해 출고 요청이 들어온 순간 접근 가능한 컨테이너를 꺼냅니다. "BB"처럼 같은 알파벳이 두 번 반복된 경우는 크레인을 사용해 요청된 종류의 모든 컨테이너를 꺼냅니다.

물류창고-1-2.drawio.png

위 그림처럼 컨테이너가 꺼내져 3번의 출고 요청 이후 남은 컨테이너는 11개입니다. 두 번째 요청은 크레인을 활용해 모든 B 컨테이너를 꺼냈음을 유의해 주세요. 세 번째 요청이 들어왔을 때 2행 2열의 A 컨테이너만 접근이 가능하고 2행 3열의 A 컨테이너는 접근이 불가능했음을 유의해 주세요.

처음 물류창고에 놓인 컨테이너의 정보를 담은 1차원 문자열 배열 storage와 출고할 컨테이너의 종류와 출고방법을 요청 순서대로 담은 1차원 문자열 배열 requests가 매개변수로 주어집니다. 이때 모든 요청을 순서대로 완료한 후 남은 컨테이너의 수를 return 하도록 solution 함수를 완성해 주세요.

제한사항
2 ≤ storage의 길이 = n ≤ 50
2 ≤ storage[i]의 길이 = m ≤ 50
storage[i][j]는 위에서 부터 i + 1번째 행 j + 1번째 열에 놓인 컨테이너의 종류를 의미합니다.
storage[i][j]는 알파벳 대문자입니다.
1 ≤ requests의 길이 ≤ 100
1 ≤ requests[i]의 길이 ≤ 2
requests[i]는 한 종류의 알파벳 대문자로 구성된 문자열입니다.
requests[i]의 길이가 1이면 지게차를 이용한 출고 요청을, 2이면 크레인을 이용한 출고 요청을 의미합니다.
테스트 케이스 구성 안내
아래는 테스트 케이스 구성을 나타냅니다. 각 그룹 내의 테스트 케이스를 모두 통과하면 해당 그룹에 할당된 점수를 획득할 수 있습니다.

그룹	총점	추가 제한 사항
#1	10%	requests에 크레인을 사용한 출고 요청만 존재합니다.
#2	15%	requests에 지게차를 사용한 출고 요청만 존재합니다.
#3	25%	requests에 컨테이너의 종류가 최대 한 번씩 등장합니다. 즉, 이전에 꺼낸 컨테이너 종류를 다시 꺼내지 않습니다.
#4	50%	제한사항 외 추가조건이 없습니다.
입출력 예
storage	requests	result
["AZWQY", "CAABX", "BBDDA", "ACACA"]	["A", "BB", "A"]	11
["HAH", "HBH", "HHH", "HAH", "HBH"]	["C", "B", "B", "B", "B", "H"]	4
입출력 예 설명
입출력 예 #1

문제 설명의 예시와 같습니다.

입출력 예 #2

물류창고-2.drawio.png

창고의 초기 상태와 모든 요청을 수행한 뒤의 상태입니다. 남은 컨테이너의 수인 4를 return 해야 합니다.
 */
/*
알고리즘 핵심
bfs
1. 창고 정리 시, 외부에서 컨테이너를 정리하는 것이 기본이 되므로 storage 배열의 사이드를 한칸씩 늘려 bfs를 수행한다.
2. 요구사항에 따라 크레인과 지게차를 사용한 컨테이너 정리를 각각 조건에 맞게 수행한다.
2-1. 지게차 시, (0,0)을 시작으로 bfs를 수행하여 요구사항의 컨테이너만을 제거하고, 그 외의 컨테이너 도달 시 종료한다.
2-2. 크레인 시, (0,0)을 시작으로 bfs를 수행하여 요구사항의 컨테이너만을 제거하고, 그 외의 컨테이너 도달 시 종료하지 않고 모든 컨테이너를 조사한다.
 */
public class 지게차와_크레인 {
    static void main() {
        String[] storage = new String[] {
                "AZWQY", "CAABX", "BBDDA", "ACACA"
        };
        String[] requests = new String[] {
                "A", "BB", "A"
        };

        Solve task = new Solve();
        System.out.println(task.solution(storage, requests));
    }

    private static class Solve {
        private class container {
            int r,c;
            String id;

            public container(int r, int c, String id) {
                this.r = r;
                this.c = c;
                this.id = id;
            }
        }
        private int ans;
        private container[][] n_storage;
        private int[][] dir = new int[][] {{0,-1}, {0,1}, {1,0}, {-1,0}};

        public int solution(String[] storage, String[] requests) {
            init_setting(storage);

            for(String s : requests) {
                if(s.length() > 1) {
                    warehouse_cleanup(s.substring(0,1),"cranes");
                } else {
                    warehouse_cleanup(s,"forklifts");
                }
                print();
            }

            return ans;
        }

        private void warehouse_cleanup(String request, String kind) {
            Queue<container> q = new LinkedList<container>();
            boolean[][] visited = new  boolean[n_storage.length][n_storage[0].length];

            q.add(new container(0, 0, "."));
            visited[0][0] = true;

            while(!q.isEmpty()) {
                container c = q.poll();

                switch (kind) {
                    case "cranes":
                        if(c.id.equals(request)) {
                            ans--;
                            n_storage[c.r][c.c].id = ".";
                        }
                        break;
                    case "forklifts":
                        if(c.id.equals(request)) {
                            ans--;
                            n_storage[c.r][c.c].id = ".";
                            continue;
                        } else if(!c.id.equals(".")) continue;
                }



                for(int[] d : dir) {
                    int nr = c.r + d[0];
                    int nc = c.c + d[1];

                    if(nr < 0 || nr >= n_storage.length || nc < 0 || nc >= n_storage[0].length || visited[nr][nc]) continue;

                    q.add(n_storage[nr][nc]);
                    visited[nr][nc] = true;
                }
            }
        }

        private void print() {
            for(int i = 0; i < n_storage.length; i++) {
                for(int j = 0; j < n_storage[i].length; j++) {
                    System.out.print(n_storage[i][j].id + " ");
                }
                System.out.println();
            }

        }

        private void init_setting(String[] storage) {
            ans = storage[0].length() * storage.length;

            n_storage = new container[storage.length + 2][storage[0].length() + 2];

            for(int i = 0; i < n_storage.length; i++) {
                for(int j = 0; j < n_storage[0].length; j++) {
                    if(i == 0 || j == 0 || i == n_storage.length - 1 || j == n_storage[0].length - 1) {
                        n_storage[i][j] = new container(i, j, ".");
                    } else {
                        n_storage[i][j] = new container(i, j, Character.toString(storage[i - 1].charAt(j - 1)));
                    }
                }
            }
        }
    }
}
