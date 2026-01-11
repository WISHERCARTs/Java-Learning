//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class CovidReporter {
    public static void main(String[] args) {
        // Object1 Default Constructor + Setter
        CovidProfile profile1 = new CovidProfile();
        profile1.setDate("2041-01-29");
        profile1.setLocation("Thailand");
        profile1.setAccCases(17023);
        profile1.setCuredCases(11396);
        profile1.setDeathCases(76);

        profile1.printCovidInfo();

        // Object 2 Parameterized Constructor เมธอดพิเศษที่ใช้สร้าง Object โดยสามารถรับค่าข้อมูลเข้ามาเพื่อตั้งค่าให้กับ attributes ของคลาสได้ทันที
        CovidProfile profile2 = new CovidProfile("2021-02-15", "Japan", 25000, 18000, 400);
        profile2.printCovidInfo();


        // Object 3 Severe Case ถ้าเกิน 10000 จะเปน yes
        CovidProfile profile3 = new CovidProfile("2024-02-15", "Switzerland", 20000, 50000, 10001);
        profile3.printCovidInfo();

        System.out.println(CovidProfile.getProfileCount()); //เพื่อนับจำนวน Covidprofile object ที่ถูกสร้างขึ้น
    }
}
