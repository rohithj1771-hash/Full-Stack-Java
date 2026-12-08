public class OddEvenCount{
    public static void main(String[] args) {
         System.out.println("Even numbers from 0 to 100 that is divisible by 3:");

        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0 && i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
