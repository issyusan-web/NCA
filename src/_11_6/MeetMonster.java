package _11_6;

public class MeetMonster {
	public static void main(String[] args) {
		Goblin goblin = new Goblin("ゴブリン", 100);
		Hero hero = new Hero(goblin);
		hero.attack();
	}
}
