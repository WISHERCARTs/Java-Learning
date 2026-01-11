//Name: Wish Nakthong
//ID: 6787074
//Section: 2

// คลาสนี้สืบทอดจาก Object3D และต้อง Override เมธอดที่เป็น Abstract
public class Sphere extends Object3D { // Sphere = ทรงกลม 
	
	//atibute
	private double radius;
	
	// Constructor: ใช้สร้าง Sphere โดยกำหนดชื่อ (_name), วัสดุ (_matType), และรัศมี (_radius)
	public Sphere(String _name, Material _matType, double _radius) {
		super(_name, _matType);
		this.radius = _radius;
	}
	
	@Override
	public double getVolume() { // 𝑣𝑜𝑙𝑢𝑚𝑒 = 4/3 × 𝑃𝐼 × 𝑟𝑎𝑑𝑖𝑢𝑠3
		return (4.0/3.0) * PI *Math.pow(radius, 3); // double result = Math.pow(base, exponent);  ค่าฐาน * ค่าชี้กำลัง
	} // 4.0/3.0 = [WaxSphere(Wax), V: 4,159,095.41
	// 4/3 = [WaxSphere(Wax), V: 3,119,321.56
	
	@Override
	public double getSurface() {
		return 4 * PI * Math.pow(radius, 2); // 𝑠𝑢𝑟𝑓𝑎𝑐𝑒 𝑎𝑟𝑒𝑎 = 4 × 𝑃𝐼 × 𝑟𝑎𝑑𝑖𝑢𝑠2
	}
	
	public double  getRadius() { //คืนค่าความยาวขอบของลูกบาศก์นี้
		return radius;
	}
}