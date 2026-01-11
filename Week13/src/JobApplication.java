//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.util.*;
public class JobApplication {
	private static Set<String> skills = new HashSet<String>(Arrays.asList("Java","HTML5","CSS3"));
	private static Map<String, Set<String>> applicants = new HashMap<String, Set<String>>();
	
	
	public static void main(String[] args) {
		//------Task1------//
		System.out.println("Task 1: create and show applicants");
		createApplicants();
		//------Task2------//
		System.out.println("Task 2: findApplicantsWithMatchSkills");
		findApplicantsWithMatchSkills();
		//------Task3------//
		System.out.println("Task 3: allApplicantsSkills");
		allApplicantsSkills();
		//------Challange------//
		System.out.println("Bonus: RankBySkills");
		RankBySkills();
		
	}
	
	public static void createApplicants() {
		//----------------YOUR CODE HERE--------------//
		// เพิ่มข้อมูลผู้สมัครแต่ละคนเข้าไปใน Map ที่ชื่อว่า applicants
		// โดย key คือชื่อผู้สมัคร (String) และ value คือชุดทักษะ (Set<String>)
		//
		applicants.put("Peter", new HashSet<>(Arrays.asList("C++", "Ruby")));
	    applicants.put("Aum", new HashSet<>(Arrays.asList("C#", "Java")));
	    applicants.put("Tip", new HashSet<>(Arrays.asList("Java", "CSS3", "HTML5")));
	    applicants.put("Jane", new HashSet<>(Arrays.asList("HTML5", "Ruby", "Java", "CSS3")));	
	    
	    // วนลูปแสดงผลข้อมูลผู้สมัครแต่ละคน
	    // ใช้ entrySet() เพื่อเข้าถึงคู่ (key-value) ใน Map
	    for (Map.Entry<String, Set<String>> entry : applicants.entrySet()) {
	    	// แสดงชื่อผู้สมัครและชุดทักษะของเขา
	    	System.out.println(entry.getKey() + " => " + entry.getValue()) ;
			
	    }
	}
	
	public static void findApplicantsWithMatchSkills() { 
		//----------------YOUR CODE HERE--------------//
		
//		for (Map.Entry<String, Set<String>> entry : applicants.entrySet()) {
//	        Set<String> applicantSkills = entry.getValue();
//
//	        // สร้างสำเนาเพื่อไม่แก้ของจริง
//	        Set<String> intersection = new HashSet<>(applicantSkills);
//	        intersection.retainAll(skills); // เหลือเฉพาะ skill ที่ตรงกัน
//
//	        if (!intersection.isEmpty()) {
//	            System.out.println(entry.getKey() + " => " + applicantSkills);
//	        }
//	    }
		
		
		// List<String> sameskill = new ArrayList<>();
		for (Map.Entry<String, Set<String>> entry : applicants.entrySet()) {
			if (entry.getValue().containsAll(skills)) {
				// sameskill.add(entry.getKey());
				System.out.println(entry.getKey() + " => " + entry.getValue());
			}
		}
	}
	public static void allApplicantsSkills() { 
		//----------------YOUR CODE HERE--------------//
		// ใช้ HashSet เพราะไม่ต้องการข้อมูลซ้ำ และไม่สนลำดับ
		HashSet<String> allSkills = new HashSet<>(); // สร้าง Set ว่าง ๆ เพื่อเก็บทักษะทั้งหมดของผู้สมัครทุกคน 
		
		 // วนลูปผ่านค่าของ Map (ซึ่งคือ Set ของ skills ของแต่ละคน)
		for (Set<String> skills : applicants.values()) {
			allSkills.addAll(skills);
		}
		
		// แสดงทักษะรวมทั้งหมด
	    System.out.println("all applicants' skills " + allSkills);
	}
	
	// จัดอันดับผู้สมัครตามจำนวนทักษะที่มีมากที่สุด Bonus
	public static void RankBySkills() {
		// สร้าง List จาก EntrySet ของ Map เพื่อให้ sort ได้
		List<Map.Entry<String, Set<String>>> sortedAppicants = new ArrayList<>(applicants.entrySet());
		
		// ใช้ Comparator เพื่อเรียงตามจำนวนทักษะ (size ของ Set)
		sortedAppicants.sort(
				Comparator.comparingInt((Map.Entry<String, Set<String>> e) -> e.getValue().size()).reversed()
			); //Comparator.comparingInt(...) → ใช้เปรียบเทียบตามจำนวนทักษะ (Set.size()) // .reversed() → สลับจากเรียงน้อย→มาก ให้เป็น มาก→น้อย
		
		//sortedApplicants.sort((a, b) -> b.getValue().size() - a.getValue().size()); แบบสั้นๆ
		
		//output
		for (Map.Entry<String, Set<String>> entry : sortedAppicants ) {
			String name = entry.getKey(); // ชื่อผู้สมัคร
			int skillcount = entry.getValue().size(); // จำนวนทักษะ .size() นับว่าใน Set มีทักษะกี่รายการ
			System.out.println(name + " : "+ skillcount + " " + entry.getValue());
		}
	}
	
	// public static void
	
	
	

}