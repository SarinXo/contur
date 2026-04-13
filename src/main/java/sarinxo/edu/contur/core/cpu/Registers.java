package sarinxo.edu.contur.core.cpu;

import lombok.Getter;
import lombok.Setter;

/**
 * Класс Registers моделирует регистры процессора.
 * <p>
 * Регистры используются CPU для:
 * хранения данных
 * выполнения арифметики
 * управления выполнением программы
 */
@Getter
@Setter
public class Registers {

    /**
     * Общие регистры процессора
     * [R0; R7]
     */
    private int[] regs = new int[8];

    /**
     * Program Counter (PC)
     * <p>
     * Указывает на адрес следующей инструкции
     * которую должен выполнить процессор.
     * CPU делает:
     * instruction = memory[PC]
     */
    private int pc = 0;

    /**
     * Stack Pointer (SP)
     * <p>
     * Указывает на вершину стека.
     * <p>
     * Используется для:
     * PUSH
     * POP
     * CALL
     * RET
     */
    private int sp = 1024;

    /**
     * Zero Flag (ZF)
     * <p>
     * Устанавливается если результат операции = 0
     * <p>
     * Используется инструкциями:
     * CMP
     * JZ
     * JNZ
     */
    private boolean zf = false;

    /**
     * Carry Flag (CF)
     * <p>
     * Показывает переполнение при арифметике.
     * <p>
     * Используется для сложных вычислений
     * и операций над большими числами.
     */
    private boolean cf = false;

    public int[] dump() {
        return regs.clone();
    }

    public void loadState(int[] data) {
        System.arraycopy(data, 0, regs, 0, regs.length);
    }

    public int get(int r) {
        return regs[r];
    }

    public void set(int r, int value) {
        regs[r] = value;
    }

    public void incPC() {
        pc++;
    }

    public void pushSP() {
        sp--;
    }

    public void popSP() {
        sp++;
    }

}
