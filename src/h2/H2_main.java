package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
benchmark(40);	

	}

	public static int[] cache = new int[1000];
	
	public static void benchmark(int n) {
		
		long start, elapsed;

        start = System.nanoTime();
        int r1 = fibonacci(n);
        elapsed = System.nanoTime() - start;
        System.out.println("fibonacci(" + n + ") = " + r1);
        System.out.println("Elapsed nanoseconds (fibonacci): " + elapsed);

        start = System.nanoTime();
        int r2 = fibonacciCached(n);
        elapsed = System.nanoTime() - start;
        System.out.println("fibonacciCached(" + n + ") = " + r2);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + elapsed);

        start = System.nanoTime();
        int r3 = iterative(n);
        elapsed = System.nanoTime() - start;
        System.out.println("iterative(" + n + ") = " + r3);
        System.out.println("Elapsed nanoseconds (iterative): " + elapsed);
		
	}
	
	public static int fibonacci(int n) {
		if(n == 1 || n == 2) return 1;
		else {return fibonacci(n-1) + fibonacci(n-2);
			
		}
	}
	
	public static int fibonacciCached(int n){
		if(n == 1 || n == 2) return 1;
		if(cache[n] != 0) return cache[n];
		
		cache[n] = fibonacciCached(n - 1)  + fibonacciCached(n - 2);
		return cache[n];
		
		
	}
	
	public static int iterative(int n) {
		if (n == 1 || n == 2) return 1;
		
		int f1 = 1;
		int f2 = 1;
		
		for(int i = 3; i <= n; i++) {
			int temp = f1 + f2;
			f1 = f2;
			f2 = temp;
		}
		return f2;
	}
}
