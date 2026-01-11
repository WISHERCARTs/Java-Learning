
/*
สร้าง Class Score
คลาส Score ใช้เก็บคะแนน 2 ส่วนหลัก ได้แก่ (1) คะแนนระยะกระโดด และ (2) คะแนนรูปแบบการลอยตัวในอากาศจากกรรมการ 6 คน เติมโค้ดให้ครบทุก method รวมถึง Constructor ในไฟล์ Score.java
เนื่องจากคะแนนลอยตัวในอากาศมาจากกรรมการ 6 คน การคำนวณต้องปรับค่าโดยการตัดคะแนนสูงสุดและต่ำสุดออกก่อนหาค่าเฉลี่ย
*/
import java.util.Arrays;
import java.util.List;

public class Score2 {
	private double jumpScore;
	private double[] styleScore; 
	
	//The constructor should set all given attributes to 0.
	public Score2() {
		//TODO: Code HERE
		this.jumpScore = 0;
		this.styleScore = new double[6];
		
	}
	
	//This method set the jumpScore to the given score
	public void setScores(double score) {
		//TODO: Code HERE
		this.jumpScore = score;
	}
	
	//This method set the styleScore to the given score
	public void setScores(double[] scores) {
		//TODO: Code HERE
		for (int i = 0; i < scores.length; i++)  {
			this.styleScore[i] = scores[i];
		}
	}
	
	//This method return the jumpScore
	public double getJumpScores() {	
		//TODO: Code HERE
		return jumpScore;
	}
	
	//This method return the styleScore
	public double[] getStyleScore() {
		//TODO: Code HERE
		return styleScore;
	}
	
   /*
    * Return the average of the scores after excluding the minimum and maximum
    * value. In short, it should return 
    *   (SUM(this.scores) - MIN(this.scores) - MAX(this.scores))/(n-2), where
    * n is the length of the score list. 
    */
	public double getCalibratedAverage() {
		
		//TODO: Code HERE
		double scores;
		double sum = 0;
		double mins[] = new double[6];
		
		for (int i = 0; i < this.styleScore.length; i++) {
			sum += styleScore[i];
		}
		
		// Array.sort(styleScore);
		for (int i = 0; i < styleScore.length; i++)  {
			mins[i] = this.styleScore[i]; //stylescore เข้่าไปใน min
		}
		
		Arrays.sort(mins);
		
		
		scores = (sum - mins[0] - mins[styleScore.length - 1]) / (styleScore.length - 2);
		
		return scores;
	}
	/*
	Expected Output
	9.5
	[5.5, 4.5, 3.5, 2.5, 1.5, 6.5]
	4.0
	 */
	//This main is for testing your output
	public static void main(String[] args) {
		Score2 s1 = new Score2();
		s1.setScores(9.5);
		s1.setScores(new double[] {5.5, 4.5, 3.5, 2.5, 1.5, 6.5});
		System.out.println(s1.getJumpScores());
		System.out.println(Arrays.toString(s1.getStyleScore()));
		System.out.println(s1.getCalibratedAverage());
	}
}
