//Name: Wish Nakthong
//ID: 6787074
//Section: 2

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;  // อันนี้ก็ควร import ด้วยนะ เพราะใน saveMoviesJSON() คุณเรียกใช้ GsonBuilder

public class MovieCatalog {
	
	private List<Movie> movies = null;
	
	MovieCatalog()
	{	
		movies = new ArrayList<Movie>();
	}
	
	public List<Movie> getAllMovies()
	{
		return movies;
	}
	
	public void loadMovies(String filename)
	{
		//********************* YOUR CODE HERE **************************//
		CSVParser csvParser = null;
		try {
			csvParser = new CSVParser(new FileReader(filename), CSVFormat.DEFAULT.withFirstRecordAsHeader());
			
			for (CSVRecord record : csvParser) { // วนอ่านทีละแถว // record คือแต่ละแถวของไฟล์ (ข้อมูลของหนัง 1 เรื่อง)
				String title = record.get("Movie Title");
				String genre = record.get("Genre");
				String leadStudio = record.get("Lead Studio");
				double audienceScore = Double.parseDouble(record.get("Audience Score %"));
				double profitability = Double.parseDouble(record.get("Profitability"));
				double rottenTomatoesScore = Double.parseDouble(record.get("Rotten Tomatoes %"));
				// ต้องใช้ Double.parseDouble() แปลงเลขที่เป็น String ให้เป็น double ด้วย (เพราะไฟล์ CSV อ่านมาจะเป็น text หมด)
				
				// เอา '$' ออกจาก Worldwide Gross
				String grossStr = record.get("Worldwide Gross").replace("$", "").replace(",", "").trim(); 
				double worldwideGross = Double.parseDouble(grossStr); //เลยต้อง .replace() เอา $ และ , ออกก่อน แล้ว ค่อย parse เป็น double
				
				int year = Integer.parseInt(record.get("Year")); //Year เป็นตัวเลข ต้องใช้ Integer.parseInt() แปลงจาก String เปน int
				
				Movie movie = new Movie(title, genre, leadStudio, audienceScore, profitability, rottenTomatoesScore, worldwideGross, year);
		        movies.add(movie);
		    
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();	
		} catch (IOException e) {
		    e.printStackTrace();
		
		}finally {
			try { if(csvParser != null) csvParser.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		
		

		//**************************************************************//
	}
	
	public List<Movie> searchByTitle(String keyword) 
	{ // searchByTitle(String keyword) : หาหนังที่ชื่อมี "keyword" ที่ส่งเข้ามา
		//********************* YOUR CODE HERE **************************//
		List<Movie> result = new ArrayList<>();  //สร้าง ArrayList เปล่าๆ ชื่อ result
		
		for (Movie movie : movies) { //วนทุก Movie ที่มีใน movies
			if (movie.getTitle().toLowerCase().contains(keyword.toLowerCase())) { // เช็กว่า title ของหนังมี keyword ที่ส่งเข้ามาไหม (ไม่สนตัวพิมพ์ใหญ่-เล็ก → .toLowerCase())
				result.add(movie); // ถ้าเจอ ➔ เอา Movie นั้นใส่ result
			}
		}
			
		
		return result; // พอวนครบ ➔ return ผลลัพธ์ออกไป
		//**************************************************************//
	}
	
	public List<Movie> searchByRottenTomatoesScores(double lowScore , double highScore)
	{ // searchByRottenTomatoesScores(double lowScore, double highScore) : หาหนังที่ RottenTomatoesScore อยู่ในช่วง low ถึง high
		//********************* YOUR CODE HERE **************************//
		List<Movie> result = new ArrayList<>();
		
		for (Movie movie : movies) {
			double score = movie.getRottenTomatoesScore();
			if (score >= lowScore && score <= highScore) { // ถ้า rottenTomatoesScore ของหนังนั้น อยู่ในช่วงที่กำหนด (>= low และ <= high) ➔ เก็บเข้า result
				result.add(movie);
			}
		}
		
		
		return result; // สุดท้าย return list ออกไป
		//**************************************************************//
	}
	
	// challange 
	public Movie findHighestGrossingMovie() { // หา หนังที่มีรายได้รวมจากทั่วโลก (worldwideGross) สูงที่สุด จากใน List movies
	    if (movies.isEmpty()) {
	        return null; // check ถ้า List movies ไม่มีหนังเลย
	    }
	    // กัน error เวลาเรียก movies.get(0) แล้วไม่มีของใน List
	    Movie bestMovie = movies.get(0); 

	    for (Movie m : movies) {
	        if (m.getWorldwideGross() > bestMovie.getWorldwideGross()) {
	            bestMovie = m;
	        }
	    }

	    return bestMovie;
	}
	
	public static void saveMoviesJSON(List<Movie> movieList, String outFilename)
	{
		//********************* YOUR CODE HERE **************************//
		try {
	        // สร้าง Gson object พร้อมเปิด pretty print
	        //Gson gson = new Gson(); //สร้าง Gson object
	        Gson gson = new GsonBuilder().setPrettyPrinting().create();
	        
	        
	        String jsonString = gson.toJson(movieList); // ใช้ gson.toJson(movieList) เพื่อแปลง List เป็น JSON String
	        

	        // เขียนลงไฟล์
	        BufferedWriter writer = new BufferedWriter(new FileWriter(outFilename));
	        writer.write(jsonString); // เขียน JSON String ลงไฟล์
	        writer.close();
	        
	    } catch (IOException e) {
	        e.printStackTrace();
		
	    }
		//**************************************************************//
	}


}
