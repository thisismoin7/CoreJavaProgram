package Method;

public class StaticMethod {
	static int count=0;
	
	public static void display() {
		count++;
		System.out.println(count);
	}

	public static void main(String[] args) {
//	StaticVariable s1=new StaticVariable();
//	StaticVariable s2=new StaticVariable();
//	StaticVariable s3=new StaticVariable();
	
	StaticMethod.display();
	StaticMethod.display();
	StaticMethod.display();
	


	}

}
