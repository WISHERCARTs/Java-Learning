//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class Cube extends Object3D {
	
	//atibute
	private double edge;
	
	// Constructor: ใช้สร้าง Cube โดยกำหนดชื่อ (_name), วัสดุ (_matType), และความยาวขอบ (_edge)
	public Cube(String _name, Material _matType, double _edge) {
		super(_name, _matType);
		this.edge = _edge;
	}
	
	// คำนวณปริมาตรของลูกบาศก์
	@Override
	public double getVolume() {
		return Math.pow(edge, 3); // double result = Math.pow(base, exponent);  ค่าฐาน * ค่าชี้กำลัง  //𝑣𝑜𝑙𝑢𝑚𝑒 = 𝑒𝑑𝑔𝑒3
	}
	
	
	@Override
	public double getSurface() {
		return 6 * Math.pow(edge, 2); // 𝑠𝑢𝑟𝑓𝑎𝑐𝑒 𝑎𝑟𝑒𝑎 = 6 × 𝑒𝑑𝑔𝑒2
	}
	
	// Getter สำหรับคืนค่าความยาวขอบของลูกบาศก์
	public double getEdge() { //คืนค่าความยาวขอบของลูกบาศก์นี้
		return edge;
	}
}