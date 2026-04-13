package sarinxo.edu.contur.core;

import sarinxo.edu.contur.core.cpu.Instruction;
import sarinxo.edu.contur.core.cpu.Opcode;

import java.util.ArrayList;
import java.util.List;

public class Assembler {

    public static Instruction[] compile(String[] code) {

        List<Instruction> program = new ArrayList<>();

        for (String line : code) {

            String[] parts = line.split(" ");

            Opcode op = Opcode.valueOf(parts[0]);

            int a = parts.length > 1 ? parse(parts[1]) : 0;
            int b = parts.length > 2 ? parse(parts[2]) : 0;

            program.add(new Instruction(op, a, b));
        }

        return program.toArray(new Instruction[0]);
    }

    private static int parse(String s) {

        if (s.startsWith("R")) {
            return Integer.parseInt(s.substring(1));
        }

        return Integer.parseInt(s);
    }
}
