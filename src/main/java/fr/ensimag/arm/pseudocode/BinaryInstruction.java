// mirroring Ima BinaryInstruction implementation for ARM architecture


package fr.ensimag.arm.pseudocode;

import java.io.PrintStream;
import org.apache.commons.lang.Validate;

/**
 * Base class for instructions with 2 operands.
 *
 * @author gl18
 * @date 01/01/2026
 */
public class BinaryInstruction extends Instruction {
    private ARMOperand operand1, operand2;

    public ARM getOperand1() {
        return operand1;
    }

    public ARM getOperand2() {
        return operand2;
    }

    @Override
    void displayOperands(PrintStream s) {
        s.print(" ");
        s.print(operand1);
        s.print(", ");
        s.print(operand2);
    }

    protected BinaryInstruction(ARM op1, ARM op2) {
        Validate.notNull(op1);
        Validate.notNull(op2);
        this.operand1 = op1;
        this.operand2 = op2;
    }
}
