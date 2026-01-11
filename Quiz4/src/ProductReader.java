import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class ProductReader {
	static ArrayList<String> obj = new ArrayList<>();
	public static ArrayList<String> getStock(){
		return obj;
	}
	
	public static void reader(String txt) {
		BufferedReader reader = null;
		File file = new File(txt);
		try {
			reader = new BufferedReader
					(new InputStreamReader
					(new FileInputStream(file)));
			String line = null;
			
			while((line = reader.readLine()) != null) {
				line = line.trim();
				if(line.isEmpty()) continue;
				obj.add(line);
			}
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(reader != null) {
					reader.close();
				}
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}
}