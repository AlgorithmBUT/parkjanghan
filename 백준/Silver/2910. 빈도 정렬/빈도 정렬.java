import java.util.*;
import java.io.*;

public class Main {
	
	public static class Unit {
		int num;
		// 1 : 3 - 숫자 1이 3번 등장
		int count = 0;
		
		// 1 : 2 - 숫자 1이 2번째로 먼저 등장함
		int time;
		
		public Unit (int num, int count, int time) {
			this.num = num;
			this.count = count;
			this.time = time;
		}
		
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int max = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		Map<Integer, Unit> map = new HashMap<>();
		int timeCount = 1;
		
		for (int i = 0; i < N; i++) {
			// 1. 인풋 받기
			int num = Integer.parseInt(st.nextToken());
			Unit unit;
			
			// 2. 처음 방문한 숫자일 경우 몇 번째로 새로운 숫자인지 맵에 저장
			if (!map.containsKey(num)) {
				unit = new Unit(num, 1, timeCount++);
				map.put(num,unit);
			} else {
				unit = map.get(num);
				unit.count++;
			}
		}
		
		List<Unit> unitList = new ArrayList<>();
		
		for (Map.Entry<Integer, Unit> entry : map.entrySet()) {
			unitList.add(entry.getValue());
		}
		
		unitList.sort((a, b) -> {
			if (a.count == b.count) {
				return Integer.compare(a.time, b.time);
			}
			
			return -Integer.compare(a.count, b.count);
		});
		
		StringBuilder sb = new StringBuilder();
		
		for (Unit unit : unitList) {
			for (int i = 0; i < unit.count; i++) {
				sb.append(unit.num).append(" ");
			}
		}
		
		System.out.println(sb.toString());
	}
}