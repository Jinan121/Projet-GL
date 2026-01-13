// mirroring IMA Instruction implementation for ARM architecture

package fr.ensimag.arm;

import java.io.PrintStream;

/**
 * ARM instruction.
 *
 * @author gl18
 * @date 01/01/2026
 */
public abstract class Instruction {
    String getName() {
        return this.getClass().getSimpleName();
    }
    abstract void displayOperands(PrintStream s);
    void display(PrintStream s) {
        s.print(getName());
        displayOperands(s);
    }
}
