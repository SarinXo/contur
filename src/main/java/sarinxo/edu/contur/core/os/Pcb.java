package sarinxo.edu.contur.core.os;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import sarinxo.edu.contur.core.cpu.Instruction;
import sarinxo.edu.contur.core.cpu.Registers;

/**
 * PCB (Process Control Block)
 * Описывает состояние процесса в системе.
 */
@Getter
@Setter
public class Pcb {

    /**
     * Идентификатор процесса
     */
    @Setter(AccessLevel.NONE)
    private int pid;
    /**
     * Состояние процесса
     */
    private ProcessState state;
    /**
     * Инструкции в программе
     */
    private Instruction[] instructions;
    /**
     * Состояние процессора, когда процесс неактивен.
     */
    private Registers registers;
    /**
     * Начало выделенной памяти для процесса
     */
    private int base;
    /**
     * Размер памяти выделенной для процессора
     */
    private int limit;

    public Pcb(int pid, Instruction[] instructions) {
        this.pid = pid;
        this.state = ProcessState.NEW;
        this.instructions = instructions;
        this.registers = new Registers();
    }

}
