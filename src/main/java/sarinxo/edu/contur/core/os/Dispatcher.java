package sarinxo.edu.contur.core.os;

import lombok.RequiredArgsConstructor;
import sarinxo.edu.contur.core.cpu.Cpu;
import sarinxo.edu.contur.core.cpu.Registers;
import sarinxo.edu.contur.core.memory.Ram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Dispatcher переключает процессы.
 * Сохраняет и восстанавливает состояние CPU.
 */
@RequiredArgsConstructor
public class Dispatcher {

    private final Scheduler scheduler;
    private final ExecutionEngine engine;
    private final Ram ram;
    private final Cpu cpu;

    private final Map<Integer, Pcb> processes = new HashMap<>();

    public void registerProcess(Pcb pcb) {
        processes.put(pcb.getPid(), pcb);
        scheduler.addProcess(pcb);
    }

    public void killProcess(int pid) {
        Pcb pcb = processes.get(pid);
        if (pcb == null) return;

        engine.kill(pid);
        scheduler.remove(pcb);
        processes.remove(pid);
        pcb.setState(ProcessState.TERMINATED);
    }

    public void dispatch(int quantum) {
        Pcb pcb = scheduler.getNextProcess();
        if (pcb == null) return;

        load(pcb);
        pcb.setState(ProcessState.RUNNING);

        ExecutionResult result = engine.execute(pcb, quantum);

        unload(pcb);

        switch (result) {
            case FINISHED, KILLED, ERROR -> {
                pcb.setState(ProcessState.TERMINATED);
                processes.remove(pcb.getPid());
            }
            case BLOCKED -> pcb.setState(ProcessState.BLOCKED);
            case TIME_SLICE_EXPIRED, INTERRUPT -> {
                pcb.setState(ProcessState.READY);
                scheduler.addProcess(pcb);
            }
        }
    }

    private void load(Pcb pcb) {
        copy(pcb.getRegisters(), cpu.getRegisters());
        ram.setInstruction(pcb.getInstructions());
    }

    private void unload(Pcb pcb) {
        copy(cpu.getRegisters(), pcb.getRegisters());
    }

    private void copy(Registers from, Registers to) {
        to.setRegs(Arrays.copyOf(from.getRegs(), from.getRegs().length));
        to.setPc(from.getPc());
        to.setSp(from.getSp());
        to.setZf(from.isZf());
        to.setCf(from.isCf());
    }

}
