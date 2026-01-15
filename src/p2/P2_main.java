package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int test = ln(16);
		System.out.println(test);
		int test2 = ln2(16);
		System.out.println(test2);
		
	}

	public static int ln(int a) {
		
		
		
		if(a % 2 != 0) return 0;
		else { return 1 + ln(a/2);	
		}
	}
	
	public static int ln2(int a) {
		int b = 0;
		if(a % 2 != 0) return 0;
		else { while(a > 1) {a = a/2; b++;}
	}
		return b;
	}
}
