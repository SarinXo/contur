package sarinxo.edu.contur;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sarinxo.edu.contur.core.Assembler;
import sarinxo.edu.contur.core.cpu.Cpu;
import sarinxo.edu.contur.core.cpu.Instruction;
import sarinxo.edu.contur.core.cpu.Opcode;
import sarinxo.edu.contur.core.memory.Ram;
import sarinxo.edu.contur.core.os.Dispatcher;
import sarinxo.edu.contur.core.os.ExecutionEngine;
import sarinxo.edu.contur.core.os.Kernel;
import sarinxo.edu.contur.core.os.Scheduler;

@SpringBootApplication
public class ConturApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConturApplication.class, args);

        Ram ram = new Ram(1024);
        Cpu cpu = new Cpu(ram);
        Scheduler scheduler = new Scheduler();
        Kernel kernel = setUp(cpu, scheduler);

        int quantum = 2;

        Assembler assembler = new Assembler();

        // ===== PROGRAM 1 =====
        String[] code1 = {
                "MOV R0 1",
                "MOV R1 5",

                "INT 0",        // печать R0
                "ADD R0 R1",    // R0 += 5
                "CMP R0 R1",    // сравнение (просто для примера)
                "JNZ 2",        // прыжок на INT 0

                "EXIT"
        };

        assembler.compile(code1);

        while (scheduler.hasProcess()) {
            kernel.tick(quantum);
        }
    }

    private static Kernel setUp(Cpu cpu, Scheduler scheduler) {
        ExecutionEngine engine = new ExecutionEngine(cpu);
        Dispatcher dispatcher = new Dispatcher(scheduler, engine, cpu);
        Kernel kernel = new Kernel(dispatcher);

        Instruction[] program1 = new Instruction[] {
                new Instruction(Opcode.MOV, 0, 5),     // R0 = 5
                new Instruction(Opcode.MOV, 1, 10),    // R1 = 10
                new Instruction(Opcode.ADD, 0, 1),     // R0 = R0 + R1
                new Instruction(Opcode.INT, 0, 0),     // print R0
                new Instruction(Opcode.EXIT, 0, 0)
        };

        Instruction[] program2 = new Instruction[] {
                new Instruction(Opcode.MOV, 0, 20),    // R0 = 20
                new Instruction(Opcode.MOV, 1, 2),     // R1 = 2
                new Instruction(Opcode.DIV, 0, 1),     // R0 = R0 / R1
                new Instruction(Opcode.INT, 0, 0),     // print R0
                new Instruction(Opcode.EXIT, 0, 0)
        };

        kernel.createProcess(program1);
        kernel.createProcess(program2);
        return kernel;
    }

}
