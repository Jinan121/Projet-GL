package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.SGE;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.POP;

/**
 * Operator "x >= y"
 * 
 * @author gl18
 * @date 01/01/2026
 */
public class GreaterOrEqual extends AbstractOpIneq {

    public GreaterOrEqual(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register) 
    {
        getLeftOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new PUSH(register));

        getRightOperand().codeGenExpr(compiler, Register.R0);

        compiler.addInstruction(new POP(register));

        compiler.addInstruction(new CMP(Register.R0, register));

        // SGE met 1 dans register si register >= R0, sinon 0
        compiler.addInstruction(new SGE(register));
    }

    @Override
    protected String getOperatorName() {
        return ">=";
    }

}
