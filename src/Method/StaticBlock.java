package Method;

public class StaticBlock {
	static int count=0;
	
	public static void display() {
		count++;
		System.out.println(count);
	}
	static {
		System.out.println("This is Block");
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
