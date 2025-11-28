package _11_6;

public class Goblin {
	// メンバ変数
	private String name;
	private int maxHp;
	private int hp;

	// コンストラクタ
	public Goblin(String name, int maxHp) {
		this.name = name;
		this.maxHp = maxHp;
		this.hp = maxHp; // 初期 HP を最大 HP に設定
		System.out.println(name + "が現れた！");
	}

	// (1)ゲッターとセッター
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMaxHp() {
		return maxHp;
	}

	public void setMaxHp(int maxHp) {
		this.maxHp = maxHp;
	}

	public int getHp() {
		return hp;
	}

	// (2)HP にマイナスの値が入るのを防ぐセッター
	public void setHp(int attackPower) {
		int rest = hp - attackPower;
		if (rest < 0) {
			rest = 0;
		}
		this.hp = rest;
	}
}
