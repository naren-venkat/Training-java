class Day7 {
    public static double myPow(double x, int n) {
        long power = n;
        if (power < 0) {
            x = 1 / x;
            power = -power;
        }
        double result = 1;
        while (power > 0) {
            if (power % 2 == 1) {
                result = result * x;
            }
            x = x * x;
            power = power / 2;
        }
        return result;
    }
    public static void main(String[] args) {
        double x = 2.0;
        int n = 10;
        double result = myPow(x, n);
        System.out.println("Base: " + x);
        System.out.println("Power: " + n);
        System.out.println("Result: " + result);
    }
}
