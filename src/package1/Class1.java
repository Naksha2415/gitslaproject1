package package1;

public class Class1 {
	private void method1() {
	System.out.println("hello");
	}
	private void method2() {
		System.out.println("hey");
	}
	public static void main(String[] args) {
		Class1 a = new Class1();
		Class1 b = new Class1();
		
		a.method1();
		b.method2();
	}

}
