//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class ButterBall extends Sphere implements Meltable, Comparable<Object3D> {
	
	// Constructor: ใช้สร้าง ButterBall โดยกำหนดชื่อ (_name) และรัศมี (_radius)
	public ButterBall(String _name, double _radius) {
		super(_name, Material.Butter, _radius);
	}
	
	// เปรียบเทียบ ButterBall สองตัวเพื่อใช้เรียงลำดับ
	@Override
	public int compareTo(Object3D o) {
		int result = Double.compare(this.getSurface(), o.getSurface()); // เรียงตาม Surface Area (พื้นที่ผิว)
		if (result == 0) {
			return this.getName().compareTo(o.getName()); // ถ้า Surface เท่ากัน ให้เรียงตามชื่อ (A-Z)
		}
        return result;

	}
	
	// แปลง ButterBall ให้เป็น Cube ที่มีชื่อ, วัสดุ, และปริมาตรเท่ากัน
	@Override
	public Object3D convertToOtherShape() {
		double edge = Math.cbrt(this.getVolume()); // คำนวณขนาดขอบของ Cube ที่มี Volume เท่ากัน
		return new Cube(this.getName(), this.getMaterial(), edge); // คืนค่า Cube ใหม่
	}
}