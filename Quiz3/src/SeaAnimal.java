public abstract class SeaAnimal {
	public String name;
	
	public SeaAnimal(String name) {
		this.name = name;
	}
	
	public abstract void move();
	
	public static void main(String[]agrs) {
		SeaAnimal[] animals = new SeaAnimal[3];
		
		animals[0] = new Fish("Fish");
		animals[1] = new Octopus("Octopus");
		animals[2] = new SeaTurtle("SeaTurtle");
		
//		for (int i = 0 ; i <= 2 ; i++) { // i < animals.length
//			animals[i].move();
//		}
		
		for (SeaAnimal animal : animals) {
			animal.move();
		}
		
	}
}