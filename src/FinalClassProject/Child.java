package FinalClassProject;

public class Child extends Parent {  // Error, Because final classes cannot be inherited
	void display() {
		System.out.println("This is child Class method" );
	}
}
