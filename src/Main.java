import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        /* 1. Сумма от 1 до N Ввод: одно целое N (N ≥ 1). Вывести: сумму 1 + 2 + … + N.

        int inputNum = read.nextInt();
        int sum = 0;

        for (int i = 0; i <= inputNum; i++){
            sum += i;
        }

        System.out.println(sum);

         */

        /* 2. Сумма квадратов нечётных ≤ N Ввод: N. Вывести: 1² + 3² + 5² + ... ≤ N. Подсказка: шаг цикла i += 2.

        int inputNum = read.nextInt();
        int squareSum = 0;

        for (int i = 1; i <= inputNum; i += 2){
            squareSum += i * i;
        }

        System.out.println(squareSum);

         */

        /* 3. Факториал N (0 ≤ N ≤ 20) Ввод: N. Вывести: N!. Подсказка: используйте long

        long inputNum = read.nextInt();
        long endNum = 1;

        for (int i = 1; i <= inputNum; i++){
            endNum *= i;
        }

        System.out.println(endNum);

         */

        /* 4. Среднее арифметическое N чисел Ввод: N, затем N целых. Вывести: среднее с точностью, например, до 3 знаков.

        double countOfNum = read.nextInt();
        double sum = 0;

        for (int i = 0; i < countOfNum; i++){
            sum += read.nextInt();
        }

        System.out.printf("%.2f", sum / countOfNum);

         */

        /* 5. Подсчёт положительных из N вводимых Ввод: N, затем N целых. Вывести: сколько из них > 0.

        int countOfNums = read.nextInt();
        int countOfPositive = 0;

        for (int i = 0; i < countOfNums; i++){
            int inputNum = read.nextInt();

            if (inputNum > 0){
                countOfPositive++;
            }
        }

        System.out.println(countOfPositive);

         */

        /* 6. Степени двойки до N Ввод: N (N ≥ 1). Вывести: 1 2 4 8 ... пока число ≤ N. Подсказка: for (long x = 1; x <= N; x *= 2).

        int inputNum = read.nextInt();

        for (int i = 1; i <= inputNum; i *= 2){
            System.out.print(i + " ");
        }

         */

        /* 7. Сумма цифр числа Ввод: неотрицательное целое n. Вывести: сумму его цифр. Подсказка: for (; n > 0; n /= 10) sum += n % 10; (обработайте n==0 отдельно).

        int inputNum = read.nextInt();
        int sum = 0;

        if (inputNum == 0){

        } else{
            for (; inputNum > 0; inputNum /= 10) sum += inputNum % 10;
        }

        System.out.println(sum);

         */

        /* 8. Разворот числа Ввод: одно число n. Вывести: n в обратном порядке.

        int inputNum = read.nextInt();
        int endNum = 0;

        for ( ; inputNum > 0; inputNum /= 10){
            endNum = endNum * 10 + inputNum % 10;
        }

        System.out.println(endNum);

         */

        /* 9. Проверка числа на простоту Ввод: n (n ≥ 2). Вывести: YES, если простое, иначе NO. Подсказка: проверять делители до i*i ≤ n (один for).

        int inputNum = read.nextInt();
        String exitText = "YES";

        for (int i = 2; i < inputNum; i++){
            if (inputNum % i == 0) {
                exitText = "NO";
                break;
            }
        }

        System.out.println(exitText);

         */

        /*10. Арифметическая прогрессия Ввод: a, d, n. Вывести: первые n членов прогрессии: a, a+d, a+2d, .... Подсказка: печатайте с пробелом, заканчивайте переводом строки.

        int startNum = read.nextInt();
        int step = read.nextInt();
        int countOfNum = read.nextInt();
        int exitNum = startNum;

        for (int i = 1; i <= countOfNum; i++){
            System.out.print(exitNum + " ");
            exitNum += step * i;
        }

        */

        // Вложенные циклы


        // Задачки из Златопольского



        /* Шахматная доска

        int width = read.nextInt();                         // буквенная сторона обычной доски - ширина
        int height = read.nextInt();                        // числовая сторона обычной доски - высота

        for (int i = 1; i <= height; i++){                  // цикл высоты

            for (int j = 1; j <= width; j++){               // цикл ширины

                if ( (j % 2 != 0 && i % 2 != 0) || (j % 2 == 0 && i % 2 == 0) ){
                    System.out.print("#");
                } else if ( (j % 2 == 0 && i % 2 != 0) || (j % 2 != 0 && i % 2 == 0) )  {
                    System.out.print(".");
                }
            }
            System.out.println();
        }

         */
    }
}