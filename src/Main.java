
public class Main {
	public static void main(String[] args) {
		Animal animal = new Dog();
		//(1)instanceof 演算子を使用した型の確認
		System.out.println(animal instanceof Dog);
		System.out.println(animal instanceof Animal);
		System.out.println(animal instanceof Tree);
	}
}

class Animal {
}

class Dog extends Animal {
}

class Tree extends Animal {
}