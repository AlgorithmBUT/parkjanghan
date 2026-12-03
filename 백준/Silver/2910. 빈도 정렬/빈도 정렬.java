import java.util.*;
import java.io.*;

public class Main {
	
	public static class Unit implements Comparable<Unit> {
		int num;	// 숫
		int count;	// 등장 횟수
		int order;
		
		public Unit(int num, int count, int order) {
			this.num = num;
			this.count = count;
			this.order = order;
		}
		
		@Override
		public int compareTo(Unit other) {
			if (this.count == other.count) return Integer.compare(this.order, other.order);
			return Integer.compare(other.count, this.count);
		}
	}
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int max = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		Map<Integer, Unit> map = new HashMap<>();
		
		int orderCount = 1;
		
		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());
			
			if (map.containsKey(num)) {
				Unit unit = map.get(num);
				unit.count++;
				
			} else {
				Unit unit = new Unit(num, 1, orderCount++);
				map.put(num, unit);
			}
		}
		
		List<Unit> unitList = new ArrayList<>(map.values());
		Collections.sort(unitList);
		
		StringBuilder sb = new StringBuilder();
		for (Unit unit : unitList) {
			for (int i = 0; i < unit.count; i++) {
				sb.append(unit.num).append(" ");
			}
		}
		System.out.println(sb.toString().trim());
	}
}
