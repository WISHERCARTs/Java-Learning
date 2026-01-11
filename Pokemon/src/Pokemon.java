import javax.swing.ImageIcon;

class Pokemon {
    private String name;
    private int hp;
    private int attack;
    private int defense;
    private ImageIcon image; // รูปโปเกมอน

    public Pokemon(String name, int hp, int attack, int defense, String imagePath) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.image = new ImageIcon(imagePath);
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    public int attack(Pokemon opponent) {
        int damage = Math.max(attack - opponent.defense, 1);
        opponent.takeDamage(damage);
        return damage;
    }

    public ImageIcon getImage() {
        return image;
    }
}
