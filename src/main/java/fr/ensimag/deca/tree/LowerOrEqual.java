package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.SLE;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.POP;


/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class LowerOrEqual extends AbstractOpIneq {
    public LowerOrEqual(AbstractExpr leftOperand, AbstractExpr rightOperand) {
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
        
        // SLE met 1 dans register si register <= R0, sinon 0
        compiler.addInstruction(new SLE(register));
    }

    @Override
    protected String getOperatorName() {
        return "<=";
    }

}
