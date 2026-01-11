public class Main1 {
	public static void main(String[]agrs) {
		 SeaAnimal[] animals = new SeaAnimal[3];
		 
		 animals[0] = new Fish("Fish");
		 animals[1] = new Octopus("Octopus");
		 animals[2] = new SeaTurtle("SeaTurtle");
		 
		 for (SeaAnimal animal : animals) {
			 animal.move();
		 }
	}
}