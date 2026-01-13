package fr.ensimag.arm.pseudocode.instructions;

import java.io.PrintStream;
import fr.ensimag.arm.pseudocode.Label;

public class BLT extends UnaryInstruction
{
    // ARM BLT takes 1 operand, later when we call it we well send a label (which inherits from operand) as parameter
    public BLT(Label label)
    {
        super(label);  
    } 
}