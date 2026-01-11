
import java.util.*;
public class L3 {
	public static void main(String[] args) {
		HashMap<String , String> color = new HashMap<>();
		color.put("red", "tung tung tung shula");
		color.put("blue", "talalay lo talala");
		
		
		for (Map.Entry<String, String> entry : color.entrySet()) {
		    System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		
		// ✅ การใช้งาน Iterator กับ Set
		Set<String> skills = new HashSet<>(); 
		skills.add("Java");
		skills.add("HTML");
		skills.add("CSS");

		Iterator<String> iterator = skills.iterator(); // สร้าง iterator // skills.iterator() → สร้างตัววน iterator จาก Set

		while (iterator.hasNext()) { // .hasNext() → ตรวจว่ามี element ถัดไปไหม
		    String skill = iterator.next(); // ดึงสมาชิกตัวถัดไป
		    System.out.println(skill);      // แสดงผล
		}
		
		
		// ✅ การใช้งาน Iterator กับ Map
		Map<String, String> phonebook = new HashMap<>();
		phonebook.put("A", "0911111111");
		phonebook.put("B", "0922222222");

		Iterator<Map.Entry<String, String>> it = phonebook.entrySet().iterator();

		while (it.hasNext()) {
		    Map.Entry<String, String> entry = it.next();
		    System.out.println(entry.getKey() + " => " + entry.getValue());
		}


	}
}