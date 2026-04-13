package sarinxo.edu.contur.core.cpu;

import lombok.Builder;

@Builder
public record Instruction(
        Opcode opcode,
        int arg1,
        int arg2
) {

}
