package Lv3;

import java.util.Comparator;
import java.util.PriorityQueue;

/*
디스크 컨트롤러
제출 내역
문제 설명
하드디스크는 한 번에 하나의 작업만 수행할 수 있습니다. 디스크 컨트롤러를 구현하는 방법은 여러 가지가 있습니다. 이 문제에서는 우선순위 디스크 컨트롤러라는 가상의 장치를 이용한다고 가정합니다. 우선순위 디스크 컨트롤러는 다음과 같이 동작합니다.

어떤 작업 요청이 들어왔을 때 작업의 번호, 작업의 요청 시각, 작업의 소요 시간을 저장해 두는 대기 큐가 있습니다. 처음에 이 큐는 비어있습니다.
디스크 컨트롤러는 하드디스크가 작업을 하고 있지 않고 대기 큐가 비어있지 않다면 가장 우선순위가 높은 작업을 대기 큐에서 꺼내서 하드디스크에 그 작업을 시킵니다. 이때, 작업의 소요시간이 짧은 것, 작업의 요청 시각이 빠른 것, 작업의 번호가 작은 것 순으로 우선순위가 높습니다.
하드디스크는 작업을 한 번 시작하면 작업을 마칠 때까지 그 작업만 수행합니다.
하드디스크가 어떤 작업을 마치는 시점과 다른 작업 요청이 들어오는 시점이 겹친다면 하드디스크가 작업을 마치자마자 디스크 컨트롤러는 요청이 들어온 작업을 대기 큐에 저장한 뒤 우선순위가 높은 작업을 대기 큐에서 꺼내서 하드디스크에 그 작업을 시킵니다. 또, 하드디스크가 어떤 작업을 마치는 시점에 다른 작업이 들어오지 않더라도 그 작업을 마치자마자 또 다른 작업을 시작할 수 있습니다. 이 과정에서 걸리는 시간은 없다고 가정합니다.
예를 들어

- 0ms 시점에 3ms가 소요되는 0번 작업 요청
- 1ms 시점에 9ms가 소요되는 1번 작업 요청
- 3ms 시점에 5ms가 소요되는 2번 작업 요청
와 같은 요청이 들어왔습니다. 이를 그림으로 표현하면 다음과 같습니다.

image.001.jpeg

이 요청을 우선순위 디스크 컨트롤러가 처리하는 과정은 다음 표와 같습니다.

시점	하드디스크	대기 큐	디스크 컨트롤러
0ms		[]
0ms		[[0번, 0ms, 3ms]]	0번 작업 요청을 대기 큐에 저장
0ms	0번 작업 시작	[]	대기 큐에서 우선순위가 높은 0번 작업을 꺼내서 작업을 시킴
1ms	0번 작업 중	[[1번, 1ms, 9ms]]	1번 작업 요청을 대기 큐에 저장
3ms	0번 작업 완료	[[1번, 1ms, 9ms]]
3ms		[[1번, 1ms, 9ms], [2번, 3ms, 5ms]]	2번 작업 요청을 대기 큐에 저장
3ms	2번 작업 시작	[[1번, 1ms, 9ms]]	대기 큐에서 우선순위가 높은 2번 작업을 꺼내서 작업을 시킴
8ms	2번 작업 완료	[[1번, 1ms, 9ms]]
8ms	1번 작업 시작	[]	대기 큐에서 우선순위가 높은 1번 작업을 꺼내서 작업을 시킴
17ms	1번 작업 완료	[]
모든 요청 작업을 마쳤을 때 각 작업에 대한 반환 시간(turnaround time)은 작업 요청부터 종료까지 걸린 시간으로 정의합니다. 위의 우선순위 디스크 컨트롤러가 처리한 각 작업의 반환 시간은 다음 그림, 표와 같습니다.

image.002.jpeg

작업 번호	요청 시각	작업 종료 시각	반환 시간
0번	0ms	3ms	3ms(= 3ms - 0ms)
1번	1ms	17ms	16ms(= 17ms - 1ms)
2번	3ms	8ms	5ms(= 8ms - 3ms)
우선순위 디스크 컨트롤러에서 모든 요청 작업의 반환 시간의 평균은 8ms(= (3ms + 16ms + 5ms) / 3)가 됩니다.

각 작업에 대해 [작업이 요청되는 시점, 작업의 소요시간]을 담은 2차원 정수 배열 jobs가 매개변수로 주어질 때, 우선순위 디스크 컨트롤러가 이 작업을 처리했을 때 모든 요청 작업의 반환 시간의 평균의 정수부분을 return 하는 solution 함수를 작성해 주세요.

제한 사항
1 ≤ jobs의 길이 ≤ 500
jobs[i]는 i번 작업에 대한 정보이고 [s, l] 형태입니다.
s는 작업이 요청되는 시점이며 0 ≤ s ≤ 1,000입니다.
l은 작업의 소요시간이며 1 ≤ l ≤ 1,000입니다.
입출력 예
jobs	return
[[0, 3], [1, 9], [3, 5]]	8
입출력 예 설명
입출력 예 #1

문제에 주어진 예와 같습니다.
문제가 잘 안풀린다면😢
힌트가 필요한가요? [코딩테스트 연습 힌트 모음집]으로 오세요! → 클릭

※ 공지 - 2024년 11월 14일 문제 지문이 리뉴얼되었습니다. 기존에 제출한 코드가 통과하지 못할 수도 있습니다.
 */
/*
알고리즘 핵심
우선순위 큐
1. 입력으로 주어진 작업들을 요청시간을 기준으로 오름차순 정렬한다.
2. 현재 시간을 기준으로 작업 요청 시간을 비교하여 대기 큐에 넣을지 결정한다.
2-a. 남은 작업이 있고, 대기 큐가 비어있다면 현재 시간을 다음 작업의 요청시간으로 설정한다.
2-b. 작업을 수행하고 업데이트된 현재 시간보다 요청 시간이 낮은 작업을 대기큐에 삽입한다.
2-c. 대기큐에 우선순위에 따라 작업을 수행하고 반환 시간과 현재 시간을 업데이트한다.
2-d. 남은 작업과 대기 큐가 모두 비어있다면 종료한다.
3. 처리된 작업의 요청시간과 처리가 완료된 시간의 차이를 총 반환시간에 누적한다.
4. 누적된 반환 시간으로 평균 반환 시간을 구한다.
 */
public class 디스크_컨트롤러 {
    static void main() {
        int[][] jobs = new int[][]{
                {0, 3}, {1, 9}, {3, 5}
        };

        Solve task = new Solve();
        System.out.println(task.solution(jobs));
    }

    private static class Solve {
        private class Job implements Comparable<Job> {
            private int job_number;
            private int request_time, task_time;

            public Job(int job_number, int request_time, int task_time) {
                this.job_number = job_number;
                this.request_time = request_time;
                this.task_time = task_time;
            }

            @Override
            public int compareTo(Job o) {
                if(Integer.compare(this.task_time, o.task_time) == 0) {
                    if(Integer.compare(this.request_time, o.request_time) == 0) {
                        return Integer.compare(this.job_number, o.job_number);
                    }
                    return Integer.compare(this.request_time, o.request_time);
                }
                return Integer.compare(this.task_time, o.task_time);
            }
        }

        private int ans;
        private int jobs_size;
        private PriorityQueue<Job> waiting_q,req_sorted_jobs;

        public int solution(int[][] jobs) {
            init_setting(jobs);

            disk_control();

            return ans;
        }

        private void disk_control() {
            int cur_time = 0;
            int all_turn_around_time = 0;

            while(!req_sorted_jobs.isEmpty() || !waiting_q.isEmpty()) {
                if(!req_sorted_jobs.isEmpty() && req_sorted_jobs.peek().request_time > cur_time && waiting_q.isEmpty()) {
                    cur_time = req_sorted_jobs.peek().request_time;
                }
                while(!req_sorted_jobs.isEmpty() && req_sorted_jobs.peek().request_time <= cur_time) {
                    waiting_q.add(req_sorted_jobs.poll());
                }

                Job job = waiting_q.poll();

                cur_time += job.task_time;
                all_turn_around_time += (cur_time - job.request_time);
            }

            ans = all_turn_around_time / jobs_size;
        }

        private void init_setting(int[][] jobs) {
            ans = 0;

            jobs_size = jobs.length;

            waiting_q = new PriorityQueue<>();

            req_sorted_jobs = new PriorityQueue<>(new Comparator<Job>() {
                @Override
                public int compare(Job o1, Job o2) {
                    return o1.request_time - o2.request_time;
                }
            });

            for(int i = 0; i < jobs.length; i++) {
                req_sorted_jobs.add(new Job(i, jobs[i][0], jobs[i][1]));
            }
        }
    }
}
