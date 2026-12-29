package Method;

public class StaticVariable {
	static int count=0;
	
	public void display() {
		count++;
		System.out.println(count);
	}

	public static void main(String[] args) {
	StaticVariable s1=new StaticVariable();
	StaticVariable s2=new StaticVariable();
	StaticVariable s3=new StaticVariable();
	
	s1.display();

	s2.display();


	s3.display();


	}

}
