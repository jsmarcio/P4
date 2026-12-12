package fibonacci;

public class Fibonacci {

	// Retorna o n-esimo termo da sequencia (0, 1, 1, 2, 3, 5, ...) de forma recursiva
	public static long calculaFibonacci(int n) {
		if (n < 2) {
			return n;
		}
		return calculaFibonacci(n - 1) + calculaFibonacci(n - 2);
	}

	// Monta um array com os n primeiros termos da sequencia
	public static long[] geraSequencia(int n) {
		long[] fibo = new long[Math.max(n, 0)];
		for (int i = 0; i < fibo.length; i++) {
			fibo[i] = calculaFibonacci(i);
		}
		return fibo;
	}
}
