import java.util.Random;

class Battle {
    private Pokemon pokemon1;
    private Pokemon pokemon2;
    private Random random;

    public Battle(Pokemon p1, Pokemon p2) {
        this.pokemon1 = p1;
        this.pokemon2 = p2;
        this.random = new Random();
    }

    public void start() {
        System.out.println("🔹 เริ่มการต่อสู้ระหว่าง " + pokemon1.getName() + " และ " + pokemon2.getName());

        while (pokemon1.isAlive() && pokemon2.isAlive()) {
            takeTurn(pokemon1, pokemon2);
            if (!pokemon2.isAlive()) break;
            takeTurn(pokemon2, pokemon1);
        }

        declareWinner();
    }

    private void takeTurn(Pokemon attacker, Pokemon defender) {
        int damage = attacker.attack(defender);
        System.out.println(attacker.getName() + " โจมตี " + defender.getName() + " และทำดาเมจ " + damage);
        System.out.println(defender.getName() + " เหลือ HP: " + defender.getHp());
    }

    private void declareWinner() {
        if (pokemon1.isAlive()) {
            System.out.println("🏆 " + pokemon1.getName() + " ชนะ!");
        } else {
            System.out.println("🏆 " + pokemon2.getName() + " ชนะ!");
        }
    }
}
