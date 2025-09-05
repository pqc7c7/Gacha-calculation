public class Hello{
	public static void main(String[] args) {
		B b = new B();
		A a = b;
		System.out.println(a.equals(b));
	}
}

class A {}
class B extends A {}