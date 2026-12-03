import java.util.Random;

public class OrderedNumbers {

    public static void main(String[] args) throws Exception {

        Random random = new Random();

        int[] numbers = new int[5000];

        long startTime = System.nanoTime();

        for (int i = 0; i < numbers.length; i++) {

            int rangeInt = random.nextInt(0, 10000);

            int j = i - 1;

            while (j >= 0 && numbers[j] > rangeInt) {
                numbers[j + 1] = numbers[j];
                j--;
            }

            numbers[j + 1] = rangeInt;
        }

        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        for (int i = 0; i < numbers.length; i++) {

            System.out.print(numbers[i] + " ");

            if ((i + 1) % 15 == 0) {
                System.out.println();
            }
        }

        long durationInMs = duration / 1_000_000;

        System.out.println();
        System.out.println("Execution time: " + durationInMs + " ms");
    }
}