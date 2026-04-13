package sarinxo.edu.contur.core.os;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Scheduler управляет очередью готовых процессов.
 * Используется простой алгоритм FCFS.
 */
public class Scheduler {

    private final Queue<Pcb> readyQueue = new LinkedList<>();
    private final Set<Pcb> blocked = new HashSet<>();
    private Pcb running;

    public void addProcess(Pcb pcb) {
        pcb.setState(ProcessState.READY);
        readyQueue.add(pcb);
    }

    public Pcb getNextProcess() {
        running = readyQueue.poll();
        return running;
    }

    public void block(Pcb pcb) {
        pcb.setState(ProcessState.BLOCKED);
        blocked.add(pcb);
        if (running == pcb) running = null;
    }

    public void unblock(Pcb pcb) {
        blocked.remove(pcb);
        addProcess(pcb);
    }

    public void remove(Pcb pcb) {
        readyQueue.remove(pcb);
        blocked.remove(pcb);
        if (running == pcb) running = null;
    }

    public boolean hasProcess() {
        return !readyQueue.isEmpty() || running != null;
    }
}
