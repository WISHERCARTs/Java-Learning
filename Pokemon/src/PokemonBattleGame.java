public class PokemonBattleGame {
    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", 50, 15, 5, null);
        Pokemon charmander = new Pokemon("Charmander", 45, 14, 4, null);

        Battle battle = new Battle(pikachu, charmander);
        battle.start();
    }
}
