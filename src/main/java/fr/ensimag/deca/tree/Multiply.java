package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.MUL;


/**
 * @author gl18
 * @date 01/01/2026
 */
public class Multiply extends AbstractOpArith {
    public Multiply(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }


     @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        getLeftOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new PUSH(register));

        getRightOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new POP(Register.R1));

        compiler.addInstruction(new MUL(Register.R1, register));
    }


    @Override
    protected String getOperatorName() {
        return "*";
    }

}
