// การใช้ HashMap

import java.util.*;
public class L2 {
	public static void main(String[] args) {
//		ArrayList<String> data = new ArrayList<>();
//		data.add("Thailand");
//		data.add("Japan");
//		data.add("China");
//		System.out.println(data.get(0));
//		System.out.println(data.get(1));
//		System.out.println(data.get(2));
		
		HashMap<String,String> countries = new HashMap<>();
		countries.put("TH", "Thailand");
		countries.put("JP", "Japan");
		countries.put("CN", "China");
		countries.remove("CN");
//		countries.clear();
		
//		System.out.println(countries.get("TH"));
//		System.out.println(countries.get("JP"));
//		System.out.println(countries.get("CN"));
		
//		System.out.println(countries.containsKey("CN")); //การค้นหรือว่าตรวจสอบ
		System.out.println(countries);
		System.out.println(countries.size());
		HashMap<Boolean,String> confirm = new HashMap<>();
		confirm.put(true, "OK");
		confirm.put(false, "Cancel");
		System.out.println(confirm);
	}
}