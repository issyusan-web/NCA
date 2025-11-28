
public class Main3 {
	public static void main(String[] args) {
		Parent parent = new Parent();
		Parent parent2 = new Child();
		Child child = new Child();
		
		parent.greet();
		parent.onlyParent();
		
		System.out.println();
		
		parent2.greet();
		parent2.onlyParent();
		//parent2.onlyChild();→ダウンキャストしないと呼べない
		((Child) parent2).onlyChild();
		
		System.out.println();
		
		child.greet();
		child.onlyChild();
		child.onlyParent();
	}
}

class Parent {
	void greet() {
		System.out.println("こんにちは（親）");
	}

	void onlyParent() {
		System.out.println("親だけのメソッド");
	}
}

class Child extends Parent {
	@Override
	void greet() {
		System.out.println("こんにちは（子）");
	}

	void onlyChild() {
		System.out.println("子だけのメソッド");
	}
}
