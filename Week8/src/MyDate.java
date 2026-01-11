//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class MyDate  {
    // Instance Variables
    private int year, month, day; // เพิ่มตัวแปรสำหรับเก็บปี เดือน วัน
    private int objectNumber; // หมายเลขของ Object นี้

    // Static Variables
    private  static  int objectCounter = 0;
    private  static  final  String[] strMonths = 
        {"January", "February", "March", "April", "May", "June", 
        "July", "August", "September", "October", "November", "December"};
        
    // constuctor รับค่าปี เดือน และวัน
    public MyDate(int aYear, int aMonth, int aDay) {
        this.year = aYear;
        this.month = aMonth;
        this.day = aDay;
        objectCounter++; // เพิ่มค่า objectCounter ทุกครั้งที่สร้าง Object ใหม่
        this.objectNumber = objectCounter; // กำหนดหมายเลขให้ Object นี้
    }

    // default constructer เขา fix มาให้ว่า
    public MyDate() {
        this(1900, 1, 1); // เรียกใช้ Constructor

    }

    // check boolean isLeapYear(int year)  // Static method: Check leap year
    public static boolean isLeapYear(int year) { // ตรวจสอบใดๆ เปนปีอธิกสุรทิน (Leap Year)
        if (year % 4 != 0) return  false; // ถ้าหาร 4 ไม่ลงตัว ไม่ใช่ปีอธิกสุรทิน
        if (year % 100 != 0) return  true; // ถ้าหาร 4 ลงตัว แต่หาร 100 ไม่ลงตัว เป็นปีอธิกสุรทิน
        return year % 400 == 0; // ถ้าหาร 400 ลงตัว ถือว่าเป็นปีอธิกสุรทิน

    }

    //getter & setter

    // คืนค่าหมายเลขของ Object นี้
    public int getObjectNumber() { return objectNumber;}

    
    public int getYear() {return  year; } // คืนค่าปี
    public int getMonth() {return month; }
    public int getDay() {return day; }

    // setDate()
    public void setDate(int aYear, int aMonth, int aDay) {
        this.setYear(aYear);
        this.setMonth(aMonth);
        this.setDay(aDay);
    }
    public void setYear(int aYear) {this.year = aYear; } // กำหนดปีใหม่
    public void setMonth(int aMonth) {this.month = aMonth; }
    public void setDay(int aDay) {this.day = aDay; }

    // คืนค่าวันที่ในรูปแบบ DD Month YYYY เช่น "05 February 2016"
    public String toString() {
        return String.format("%02d %s %04d", day, strMonths[month-1], year); // month -1 เพราะ index เริ่มต้นที่ 0 | %d แทนค่าตัวเลขจำนวนเต็ม (int) | %s ใช้แทนค่า สตริง (String) | "%04d" แสดงเลข 4 หลักเสมอ (ถ้าหลักเดียวให้เติม 0 ด้านหน้า)
    }

    //BONUS optional

    boolean result = isLeapYear(year);
    
    public int dayInMonth(int year, int month) {
        if (month == 2) { 
            return isLeapYear(year) ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        } else {
            return 31;
        }
    }

    public MyDate nextDay() {
        if (month == 12 && day == 31) { // กรณีวันที่ 31 ธันวาคม -> เปลี่ยนเป็น 1 มกราคมของปีถัดไป
            year++; 
            month = 1;
            day = 1;
        } else if (day == dayInMonth(year, month)) { // กรณีวันสุดท้ายของเดือน -> เปลี่ยนเป็นวันที่ 1 ของเดือนถัดไป
            month++;
            day = 1;
        } else { // กรณีทั่วไป -> เพิ่มวันขึ้น 1
            day++;
        }
        return this; // คืนค่า object ปัจจุบัน
    }
    public MyDate nextMonth() {
    	if (month == 12 ) { // ถ้าเป็นธันวาคม -> ข้ามไปมกราคมของปีถัดไป
            year++; 
            month = 1;
        } else if (day == dayInMonth(year, month)) { // กรณีวันสุดท้ายของเดือน -> เปลี่ยนเป็นวันที่ 1 ของเดือนถัดไป
            month++;
        } else {
        	month++;
        }
    	
        return this; // คืนค่า object ปัจจุบัน
    }
    public MyDate nextYear() {
    	year++;
    	if (month == 2 && day == 29 && !isLeapYear(year)) {
    		day = 28;	
    	}
    	return this;
    }
    public MyDate previousDay() {
    	if (month == 1	 && day == 1) { // ถ้าเป็น 1 มกราคม -> ย้อนกลับไป 31 ธันวาคมของปีก่อนหน้า
    		year--;
    		month = 12;
    		day = 31;
    	} else if (day == 1) { // ถ้าวันนี้เป็นวันแรกของเดือน -> ย้อนกลับไปเดือนก่อนหน้า
    		if (month == 5 || month == 7 || month == 10 || month == 12) {
    			month--;
    			day = 30;
    		}
    		else if(result != true && month == 3 && day == 1) {
    			month--;
    			day = 29;
    		}else if (day == 1) {
    			month --;
    			day =28;
    		}
    	} else {
    		day--; // กรณีทั่วไป -> ลดวันลง 1
    	}
    	return this;
    }
    public MyDate previousMonth() { // ถ้าเป็นมกราคม -> ย้อนกลับไปธันวาคมของปีก่อนหน้า
    	if (month == 1) { 
    		year--;
    		month = 12;
    	} else if (month == 3) {
    		month--; // ลดเดือนลง 1
    		
    	}
    	
    	
    	return this;
    }
    public MyDate previousYear() {
    	year--; // ลดปีลง 1
    	
    	if (month == 2 && day == 29 && !isLeapYear(year)) { // ถ้าเป็น 29 กุมภาพันธ์ และปีก่อนหน้าไม่ใช่ Leap Year -> เปลี่ยนเป็น 28 กุมภาพันธ์
    		day = 28;
    	}
    	return this;
    }
}