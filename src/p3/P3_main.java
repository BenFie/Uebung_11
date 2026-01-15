package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int test = kapital(1004, 0, 1.05);
		System.out.println(test);
	}

	public static int kapital(int a, int b, double c) {//a = Kapital, b = Jahre, c = Zinssatz
		if(b == 0) return a;
		
		else {return (int)(c * kapital(a, b-1, c));
	}
		
	public static int kapital2(int a, int b, int c) {
		if(b == 0) return a;
		
		else {
	}
	}
}
