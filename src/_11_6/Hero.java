package _11_6;

public class Hero {
	int attackPower = 15;
	Goblin goblin; // 敵キャラクターの参照を保持

	// コンストラクタ
	public Hero(Goblin goblin) {
		this.goblin = goblin;
	}

	public void attack() {
		System.out.println("主人公の攻撃！");
		goblin.setHp(attackPower);
		System.out.println(goblin.getName() + "に" + attackPower + "のダメージ！");
		System.out.println(goblin.getName() + "の残り HP：" + goblin.getHp());
	}
}
