package sarinxo.edu.contur.core.cpu;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import sarinxo.edu.contur.core.memory.Ram;


@Slf4j
public class Cpu {

    private final Alu alu;
    @Getter
    private final Registers registers;
    private final Ram memory;

    public Cpu(Ram memory) {
        this.memory = memory;
        this.registers = new Registers();
        this.alu = new Alu();
    }

    public boolean step() {
        Instruction instr = memory.fetch(registers.getPc());
        Opcode op = instr.opcode();
        int a = instr.arg1();
        int b = instr.arg2();

        switch (op) {
            case MOV -> registers.set(a, b);
            case ADD -> registers.set(a, alu.add(registers.get(a), registers.get(b)));
            case SUB -> registers.set(a, alu.sub(registers.get(a), registers.get(b)));
            case MUL -> registers.set(a, alu.mul(registers.get(a), registers.get(b)));
            case DIV -> registers.set(a, alu.div(registers.get(a), registers.get(b)));
            case LOAD -> registers.set(a, memory.read(b));
            case STORE -> memory.write(b, registers.get(a));

            case JMP -> {
                registers.setPc(a);
                return true;
            }

            case CMP -> registers.setZf(registers.get(a) == registers.get(b));

            case JZ -> {
                if (registers.isZf()) {
                    registers.setPc(a);
                    return true;
                }
            }

            case JNZ -> {
                if (!registers.isZf()) {
                    registers.setPc(a);
                    return true;
                }
            }

            case PUSH -> {
                registers.pushSP();
                memory.write(registers.getSp(), registers.get(a));
            }

            case POP -> {
                registers.set(a, memory.read(registers.getSp()));
                registers.popSP();
            }

            case CALL -> {
                registers.pushSP();
                memory.write(registers.getSp(), registers.getPc() + 1);
                registers.setPc(a);
                return true;
            }

            case RET -> {
                int addr = memory.read(registers.getSp());
                registers.popSP();
                registers.setPc(addr);
                return true;
            }

            case INT -> handleInterrupt(a);

            case EXIT -> {
                return false;
            }
        }

        registers.incPC();
        return true;
    }

    public void handleInterrupt(int code) {
        switch (code) {
            case 0 -> System.out.println(registers.get(0));
            case 1 -> System.out.println("LAN: " + registers.get(0));
        }
    }

}
