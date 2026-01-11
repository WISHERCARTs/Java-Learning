import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
public class StudentManager {
	public static void main(String[] args) throws IOException {
		BufferedWriter writer = null;
		File file = new File("student.txt");
		Student[] st = new Student[3];
		st[0] = new Student("Alice",78);
		st[1] = new Student("Bob",82);
		st[2] = new Student("Charlie",91);
		
		try {
			writer = new BufferedWriter(new FileWriter(file));
			for(Student s:st) {
				writer.append("ชื่อ: "+s.getName()+", คะแนน: "+s.getScore()+"\n");
			}
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(writer != null) {
					writer.close();
				}
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
}