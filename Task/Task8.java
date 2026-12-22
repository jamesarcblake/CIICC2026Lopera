public class Task8 {

    public static int cumulativeSum(int... numbers) {
        int totalSum = 0;

        for (int n : numbers) {
            int currentSum = 0;

            for (int i = 1; i <= n; i++) {
                currentSum += i;
            }

            System.out.println("Cumulative sum for " + n + " = " + currentSum);
            totalSum += currentSum;
        }

        return totalSum;
    }

    public static void main(String[] args) {
        int result = cumulativeSum(4, 5, 10);
        System.out.println("Total sum of all parameters: " + result);
    }
}