package sarinxo.edu.contur.core.cpu;

/**
 * Набор инструкций (Instruction Set Architecture - ISA)
 * для виртуального процессора.
 * <p>
 * Каждая команда выполняется CPU во время цикла:
 * FETCH -> DECODE -> EXECUTE
 */
public enum Opcode {
    //математические
    /**
     * MOV R, VALUE
     * Перемещает значение VALUE в регистр R
     */
    MOV,
    /**
     * ADD R1, R2
     * Складывает значения двух регистров
     */
    ADD,
    /**
     * MUL R1, R2
     * Умножает два регистра
     */
    MUL,
    /**
     * SUB R1, R2
     * Вычитает значение регистра R2 из R1
     */
    SUB,
    /**
     * DIV R1, R2
     * Делит R1 на R2
     */
    DIV,

    /**
     * LOAD R, ADDRESS
     * Загружает значение из памяти в регистр
     * R = memory[ADDRESS]
     */
    LOAD,
    /**
     * STORE R, ADDRESS
     * Сохраняет значение регистра в память
     * memory[ADDRESS] = R
     */
    STORE,

    /**
     * JMP ADDRESS
     * Безусловный переход
     * PC = ADDRESS
     * Используется для циклов и переходов
     */
    JMP,
    /**
     * CMP R1, R2
     * Сравнивает два регистра.
     * Результат сохраняется во флагах процессора.
     * Устанавливает:
     * ZF (Zero Flag)
     */
    CMP,
    /**
     * JZ ADDRESS
     * Переход если Zero Flag == true
     * Используется после CMP
     * if (ZF == true)
     *     PC = ADDRESS
     */
    JZ,
    /**
     * JNZ ADDRESS
     * Переход если Zero Flag == false
     */
    JNZ,

    //стек
    /**
     * PUSH R
     * Помещает значение регистра в стек
     * SP = SP - 1
     * memory[SP] = R
     */
    PUSH,
    /**
     * POP R
     * Извлекает значение из стека в регистр
     * R = memory[SP]
     * SP = SP + 1
     */
    POP,
    /**
     * CALL ADDRESS
     * Вызов функции
     * 1 сохраняет адрес возврата в стек
     * 2 прыгает на ADDRESS
     * PUSH PC
     * PC = ADDRESS
     */
    CALL,
    /**
     * RET
     * Возврат из функции
     * PC = POP()
     */
    RET,

    //многопоточка
    /**
     * INT
     * Программное прерывание.
     * Используется для вызова ядра ОС.
     * Примеры:
     * печать
     * сеть
     * ввод/вывод
     */
    INT,
    /**
     * EXIT
     * Завершение программы или процесса
     * CPU прекращает выполнение программы
     */
    EXIT
}
