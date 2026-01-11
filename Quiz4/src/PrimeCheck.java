public class PrimeCheck {

    public static boolean isPrime(int n) {
        return isPrimeHelper(n, 2);
    }

    private static boolean isPrimeHelper(int n, int divisor) {
        if (n <= 1) return false;
        if (divisor * divisor > n) return true;
        if (n % divisor == 0) return false;
        return isPrimeHelper(n, divisor + 1);
    }
    
    private static int factorial(int number) {
    	if (number <= 1) {
    		return  1;
    	}
    	return number * factorial(number-1);
    }

    public static void main(String[] args) {
    	System.out.println(factorial(12));
        int num = 29;
        if (isPrime(num)) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
    }
}