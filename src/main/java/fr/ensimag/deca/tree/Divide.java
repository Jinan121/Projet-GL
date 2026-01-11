package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.DIV;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.QUO;

/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class Divide extends AbstractOpArith {
    public Divide(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }


    @Override
    protected String getOperatorName() {
        return "/";
    }


    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        getLeftOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new PUSH(register));

        getRightOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new POP(Register.R1));

        if (getType().isInt())
        {
            // on utilise QUO pour la div entiere
            compiler.addInstruction(new QUO(register, Register.R1));
        }
        else
        {
            //on yutilise DIV pour la div flottante
            compiler.addInstruction(new DIV(register, Register.R1));
        }
        
        if (!register.equals(Register.R1))
        {
            compiler.addInstruction(new LOAD(Register.R1, register));
        }
    }




}
