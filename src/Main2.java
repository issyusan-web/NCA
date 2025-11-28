
public class Main2 {
	public static void main(String[] args) {
		String msg = "Hello";
		String msg2 = new String("Hello");
		String msg3 = "Hello";
		System.out.println(msg.equals(msg2));
		System.out.println(msg == msg2);
		System.out.println(msg.equals(msg3));
		System.out.println(msg == msg3);
	}
}
