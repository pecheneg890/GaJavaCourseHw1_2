import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Возможные операции
 */
enum Operation {
    SUM("+"),
    SUBTRACT("-"),
    MULTIPLY("*"),
    DIVIDE("/"),
    INT_DIVIDE("//"),
    POWER("^"),
    REMAINDER("%");

    private final String symbol;

    Operation(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Операция из символа
     */
    public static Operation fromSymbol(String symbol) {
        for (Operation operation : values()) {
            if (operation.symbol.equals(symbol)) {
                return operation;
            }
        }
        throw new IllegalArgumentException("Операция не найдена");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Консольный калькулятор. Введите выражение в формате 'число1 оператор число2'");
        System.out.println("Поддерживаемые операторы: \n+ сложение \n- вычитание");
        System.out.println("* умножение\n/ деление \n// целочисленное деление \n^ возведение в степень");
        System.out.println("% остаток от деления");
        System.out.println("для выхода из калькулятора наберите exit");

        while (true){
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                System.out.println("Выход...");
                break;
            }
            calculate(input);
        }
        scanner.close();
    }

    /**
     * Вычисление выражения
     */
    static void calculate(String input){
        //парсинг ввода
        String[] group = parseInput(input);
        String result = "";
        if (group.length == 0){
            System.out.println("Неверное выражение. Введите еще раз");
            return;
        }

        //выделение аргументов и оператора
        int a = Integer.parseInt(group[0]);
        Operation operand = Operation.fromSymbol(group[1]);
        int b = Integer.parseInt(group[2]);

        //вычисление результата
        try {
            switch (operand) {
                case SUM:
                    result = String.valueOf(sum(a, b));
                    break;
                case SUBTRACT:
                    result = String.valueOf(subtract(a, b));
                    break;
                case MULTIPLY:
                    result = String.valueOf(multiply(a, b));
                    break;
                case DIVIDE:
                    result = String.valueOf(divide(a, b));
                    break;
                case INT_DIVIDE:
                    result = String.valueOf(integerDivide(a, b));
                    break;
                case POWER:
                    result = String.valueOf(power(a, b));
                    break;
                case REMAINDER:
                    result = String.valueOf(getRemainder(a, b));
            }
            System.out.println("Результат: " + result);
        } catch(Exception err){
            System.out.println(err.getMessage());
        }
    }

    /**
     * Парсинг ввода.
     * Если ввод корректен будет возвращен массив из 3 элементов число1, оператор, число2
     * Если некорректный, массив будет пустой
     */
    static String[] parseInput(String input){
        String[] groups;
        Pattern pattern = Pattern.compile("(\\d+)\\s*(\\+|-|\\*|/|//|\\^|%)\\s*(\\d+)");
        Matcher matcher = pattern.matcher(input);
        if (matcher.matches()) {
            groups = new String[matcher.groupCount()];
            for (int i = 1; i <= matcher.groupCount(); i++) {
                groups[i-1] = matcher.group(i);
            }
        } else groups = new String[0];
        return groups;
    }

    /**
     * Суммирование
     */
    static int sum(int a, int b){
        return a + b;
    }

    /**
     * Вычитание
     */
    static int subtract(int a, int b){
        return a - b;
    }

    /**
     * Умножение
     */
    static int multiply(int a, int b){
        return a * b;
    }

    /**
     * Деление
     */
    static float divide(int a, int b) throws Exception {
        if (b==0) throw new Exception("Ошибка деления на 0");
        return (float) a / b;
    }

    /**
     * Целочисленное деление
     */
    static int integerDivide(int a, int b){
        return a / b;
    }

    /**
     * Возведение в степень
     */
    static int power(int a, int b){
        return (int) Math.pow(a, b);
    }

    /**
     * Получение остатка от деления
     */
    static int getRemainder(int a, int b){
        return a % b;
    }
}