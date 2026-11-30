import java.util.*;
import java.io.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		
		Comparator<String> byName = (a, b) -> {
			return a.compareTo(b);
		};
		
		Map<String, Integer> map = new TreeMap<>(byName);
		
		for (int i = 0; i < N; i++) {
			String str = br.readLine();
			int idx = str.indexOf('.');
			str = str.substring(idx + 1);
			
			map.put(str, map.getOrDefault(str, 0) + 1);
		}
		
		
		StringBuilder sb = new StringBuilder();
		
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			sb.append(entry.getKey()).append(" ").append(entry.getValue()).append("\n");
		}
		
		System.out.println(sb.toString());
	}
}