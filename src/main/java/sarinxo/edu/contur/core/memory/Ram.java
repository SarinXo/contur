package sarinxo.edu.contur.core.memory;

import sarinxo.edu.contur.core.cpu.Instruction;

import java.util.Arrays;

public class Ram {

    private final int capacity;
    private final int[] memory;
    private Instruction[] instructions;

    public Ram(int capacity) {
        this.capacity = capacity;
        this.memory = new int[capacity];
    }

    public void write(int address, int value) {
        validateAddress(address);
        memory[address] = value;
    }

    public int read(int address) {
        validateAddress(address);
        return memory[address];
    }

    public void writeInstruction(int address, Instruction instruction) {
        validateAddress(address);
        instructions[address] = instruction;
    }
    
    public void setInstruction(Instruction[] instructions) {
        this.instructions = instructions;
    }

    public Instruction fetch(int address) {
        validateAddress(address);
        return instructions[address];
    }

    public int size() {
        return memory.length;
    }

    public void clear() {
        Arrays.fill(memory, 0);
        Arrays.fill(instructions, null);
    }

    private void validateAddress(int address) {
        if (address < 0 || address >= capacity) {
            throw new IllegalArgumentException("Invalid address");
        }
    }
}
