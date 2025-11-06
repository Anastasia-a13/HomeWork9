import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        int[] inputArray1 = {15000, 18500, 25000, 7900, 11200};
        float[] outputArray1 = new float[4];
        int sum = 0;
        for (int payment : inputArray1) {
            sum += payment;
        }
        outputArray1[0] = sum;
        int max = inputArray1[0];
        for (int payment : inputArray1) {
            if (payment > max) {
                max = payment;
            }
        }
        outputArray1[1] = max;
        int min = inputArray1[0];
        for (int payment : inputArray1) {
            if (payment < min) {
                min = payment;
            }
        }
        outputArray1[2] = min;
        outputArray1[3] = (float) sum / inputArray1.length;
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));
        System.out.println("Задача №2");
        int[] inputArray2 = {78800, 89300, 64500, 93000, 85700};
        float[] outputArray2 = new float[5];
        int i = 0;
        for (int tax : inputArray2) {
            outputArray2[i] = tax * 0.13f;
            i++;
        }
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));
        System.out.println("Задача №3");
        int[] inputArray3 = {3000, 9000, 4900, 15000, 8000};
        boolean[] outputArray3 = new boolean[5];
        int index = 0;
        for (int bonus : inputArray3) {
            outputArray3[index] = bonus > 5000;
            index++;
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));
        System.out.println("Задача №4");
        int[] inputArray4 = {18800, 19300, -6450, 9300, 5700};
        boolean[] outputArray4 = new boolean[1];
        boolean balancePozitive = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                balancePozitive = false;
                break;
            }
        }
        outputArray4[0] = balancePozitive;
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + Arrays.toString(outputArray4));
        System.out.println("Задача №5");
        int[] inputArray5 = {2_585_613, -1_302_512, 737_369, 989_562, -687_158};
        int[] outputArray5 = new int[1];
        int profitableMonth = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                profitableMonth++;
            }
        }
        outputArray5[0] = profitableMonth;
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + Arrays.toString(outputArray5));
    }
}