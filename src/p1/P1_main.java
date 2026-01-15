package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
double test = potenz(8.37, 3);

System.out.println(test);
	}

	public static double potenz(double a, int b) {
		
		double result = 1.0;
		
		if(b == 0 && a > 0) return 1.0;
		
		else {for(int i = 0; i < b; i++) {
			result = result * a;
		}
		}
		return result;
	}


public static double potenz2(double a, int b) {
	
	if(b == 0 && a > 0) return 1.0;
	
	else {
	return a * potenz2(a, b-1);
}
}
}
