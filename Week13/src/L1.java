// การใช้ HashSet LinkedHashSet TreeSet

import java.util.TreeSet;
public class L1 {
	public static void main(String[] args) {
		// HashSet<String> data = new LinkedHashSet<>(); 
		// LinkedHashSet<String> data = new LinkedHashSet<>(); //คล้าย ArrayList แค่เปลี่ยนชื่อ
		TreeSet<String> data = new TreeSet<>();
		data.add("JAVA");
		data.add("PHP");
		data.add("Python");
		data.add("C#");
		data.add("Dart");
		data.add("Assembly");
		data.add("R");
		data.add("Go");
		// data.remove("PHP");
		// data.clear();
		System.out.println(data);
		// System.out.println(data.contains("PHP"));
		System.out.println(data.size());
	}
}