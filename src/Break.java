
public class Break {

	public static void main(String[] args) {
	int i=0;
	while(i<=20) {
		i++;
		if(i==10) {
			continue;
		}
		if(i==21)
		{
			break;
		}
		System.out.println(i);
	}

	}

}
