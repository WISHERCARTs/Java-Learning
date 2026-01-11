//Name: Wish Nakthong
//ID: 6787074
//Section: 2

//Task1
class CovidProfile {
    private String date;
    private String location;
    private int accumulatedCases;
    private int curedCases;
    private int deathCases;
    
    //Challenge Bonus 1
    //Static variable นับจำนวน Object ที่ถูกสร้าง
    private static int profileCount = 0;
    
    //Task2
    //defualt constructer
    public CovidProfile(){
        this.date = "none";
        this.location = "none";
        this.accumulatedCases = 0;
        this.curedCases = 0;
        this.deathCases = 0;
    }

    //constucter
    
    public CovidProfile(String date, String location, int accumulatedCases, int curedCases, int deathCases){
        this.date = date;
        this.location = location;
        this.accumulatedCases = accumulatedCases;
        this.curedCases = curedCases;
        this.deathCases = deathCases;
        profileCount++; // เพิ่มจำนวน Object ทุกครั้งที่สร้าง //Challenge Bonus
    }

    // Task 3
    //getter
    public String getDate(){
        return date;
    }
    public String getLocation(){
        return location;
    }
    public int getAccCases(){
        return accumulatedCases;
    }
    public int getCuredCases(){
        return curedCases;
    }
    public int getDeathcase(){
        return deathCases;
    }
    
    //setter
    public void setDate(String dates){
        this.date = dates;
    }
    public void setLocation(String locations){
        this.location = locations;
    }
    public void setAccCases(int accCasess){
        this.accumulatedCases = accCasess;
    }
    public void setCuredCases(int curedCasess){
        this.curedCases = curedCasess;
    }
    public void setDeathCases(int deathCases){
        this.deathCases = deathCases;
    }
    
    // Task 4: Method printCovidInfo()
    public void printCovidInfo() {
        System.out.println(location + " at " + date);
        System.out.println("Accumulative Patient: " + accumulatedCases);
        System.out.println("Cured Patient: "+ curedCases);
        System.out.println("Death Case: " + deathCases);
        System.out.println("Severe: " + (isSevere() ? "Yes" : "No")); // เรียกใช้ isSevere() // ? : == if-else
        System.out.println(); //อ่านง่าย
    }
    // Challenge 1: Getter สำหรับจำนวน Object ทั้งหมด
    public static int getProfileCount() {
        return profileCount;
    }
    // Challenge 2: Method isSevere()
    public boolean isSevere() {
        return deathCases > 10000;
    }

    
    
}