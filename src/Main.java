import java.util.Scanner;

public class Main {
    record inputData(double x, double n, double e) {
    }

    record outData(double sumN, double sumBiggerE, double sumBiggerE10, double value) {
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inputData inputData = readConsole(scanner);
        outData outData = calc(inputData);
        System.out.println("Сумма n слагаемых заданного вида: " + outData.sumN);
        System.out.println("Сумма тех слагаемых, которые по абсолютной величине больше e: " + outData.sumBiggerE);
        System.out.println("Сумма тех слагаемых, которые по абсолютной величине больше e/10: " + outData.sumBiggerE10);
        System.out.println("Значение функции с помощью методов Math: " + outData.value);
    }

    static inputData readConsole(Scanner scanner) {
        System.out.print("Введите x, n, e: ");
        double x = scanner.nextDouble();
        double n = scanner.nextDouble();
        double e = scanner.nextDouble();
        return new inputData(x, n, e);
    }


    static outData calc(inputData inputData) {
        double sumN = 0, sumBiggerE = 0, sumBiggerE10 = 0;
        double an = 1;
        int n = 0;
        boolean finishFlagE = false;
        boolean finishFlagN = false;
        while (true) {
            if (Math.abs(an) > inputData.e) {
                sumBiggerE += an;
            }

            if (Math.abs(an) > inputData.e / 10) {
                sumBiggerE10 += an;
            } else {
                finishFlagE = true;
            }

            if (n < inputData.n) {
                sumN += an;
            } else {
                finishFlagN = true;
            }

            if (finishFlagE && finishFlagN) {
                break;
            }

            n++;
            an = f(n, an, inputData.x);
        }

        double value = 1 / Math.sqrt(1 + inputData.x);

        return new outData(sumN, sumBiggerE, sumBiggerE10, value);
    }


    static double f(double n, double an1, double x) {
        double an = -1 * an1 * (2 * n - 1) / (2 * n) * x;
        return an;
    }
}