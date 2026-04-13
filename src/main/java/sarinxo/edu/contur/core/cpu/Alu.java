package sarinxo.edu.contur.core.cpu;

/**
 * Выполнение мат операций
 */
public class Alu {

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        if (b == 0)
            throw new RuntimeException("Деление на 0");

        return a / b;
    }

    public int cmp(int a, int b) {
        if (a > b) return 1;
        if (a == b) return 0;

        return -1;
    }

}
