import java.util.*;
import java.io.*;

public class Main {
	
	public static int N;
	public static Map<String, Integer> map;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		N = Integer.parseInt(br.readLine());
		map = new TreeMap<>();
		
		for (int i = 0; i < N; i++) {
			String str = br.readLine();
			int idx = str.indexOf('.');
			String sub = str.substring(idx+1);
			
			map.put(sub, map.getOrDefault(sub, 0) + 1);
			// System.out.println(sub);
			
		}
		
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}
}