package sarinxo.edu.contur.core.os;

import sarinxo.edu.contur.core.cpu.Instruction;

/**
 * Kernel — ядро ОС.
 * Управляет процессами, scheduler и устройствами.
 */
public class Kernel {

    private final Dispatcher dispatcher;
    private int nextPid = 0;

    public Kernel(Dispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    public Pcb createProcess(Instruction[] program) {
        Pcb pcb = new Pcb(nextPid++, program);
        dispatcher.registerProcess(pcb);
        return pcb;
    }

    public void killProcess(int pid) {
        dispatcher.killProcess(pid);
    }

    public void tick(int quantum) {
        dispatcher.dispatch(quantum);
    }

}
