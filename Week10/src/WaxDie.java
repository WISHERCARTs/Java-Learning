//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class WaxDie extends Cube implements Meltable, Comparable<Object3D> {
	
	// Constructor: ใช้สร้าง WaxDie โดยกำหนดชื่อ (_name) และขนาดขอบ (_edge)
	public WaxDie(String _name, double _edge) {
		super(_name, Material.Wax, _edge); // Material เป็น enum ที่อยู่ภายในคลาส Object3D // และตั้งค่าวัสดุเป็น Wax
		
	}
	
	// เปรียบเทียบ WaxDie สองตัวเพื่อใช้เรียงลำดับ
	@Override
	public int compareTo(Object3D o) {
		int result = Double.compare(this.getVolume(), o.getVolume()); // Double.compare(x, y) ทำงานดังนี้:
		if (result == 0) { //คืนค่า ลบ (-1) ถ้า x น้อยกว่า y //คืนค่า ศูนย์ (0) ถ้า x เท่ากับ y //คืนค่า บวก (1) ถ้า x มากกว่า y
			return this.getName().compareTo(o.getName()); //  ถ้า volume เท่ากัน ให้ใช้ this.getName().compareTo(o.getName()) เพื่อเรียงตามตัวอักษร
		}
		return result;
	}
	
	// แปลง WaxDie ให้เป็น Sphere ที่มีชื่อ, วัสดุ, และปริมาตรเท่ากัน
	@Override
	public Object3D convertToOtherShape() {
		double radius = Math.cbrt((3.0 * this.getVolume()) / (4.0 * PI)); // คำนวณรัศมีของ Sphere ที่มี Volume เท่ากัน
		return new Sphere(this.getName(), this.getMaterial(), radius); // คืนค่า Sphere ใหม่
	}
	
}