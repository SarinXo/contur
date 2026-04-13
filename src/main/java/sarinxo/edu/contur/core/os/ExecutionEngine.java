package sarinxo.edu.contur.core.os;

import lombok.RequiredArgsConstructor;
import sarinxo.edu.contur.core.cpu.Cpu;

import java.util.HashSet;
import java.util.Set;

@RequiredArgsConstructor
public class ExecutionEngine {

    private final Cpu cpu;
    private final Set<Integer> killed = new HashSet<>();

    public void kill(int pid) {
        killed.add(pid);
    }

    public ExecutionResult execute(Pcb pcb, int quantum) {
        for (int i = 0; i < quantum; i++) {

            if (killed.contains(pcb.getPid())) {
                return ExecutionResult.KILLED;
            }

            boolean alive = cpu.step();

            if (!alive) {
                return ExecutionResult.FINISHED;
            }
        }
        return ExecutionResult.TIME_SLICE_EXPIRED;
    }
}
