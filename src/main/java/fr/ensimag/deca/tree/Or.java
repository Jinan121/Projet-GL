package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.Label;
import fr.ensimag.ima.pseudocode.instructions.BEQ;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.BRA;

/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class Or extends AbstractOpBool {

    public Or(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        Label endLabel = new Label("or_end_" + compiler.getLabelCounter());
        Label trueLabel = new Label("or_true_" + compiler.getLabelCounter());

        getLeftOperand().codeGenExpr(compiler, register);
        
        compiler.addInstruction(new CMP(0, register));

        compiler.addInstruction(new BEQ(new Label("or_eval_right_" + (compiler.getLabelCounter() - 1))));

        compiler.addInstruction(new LOAD(1, register));

        compiler.addInstruction(new BRA(endLabel));

        compiler.addLabel(new Label("or_eval_right_" + (compiler.getLabelCounter() - 1)));  
        getRightOperand().codeGenExpr(compiler, register);

        compiler.addLabel(endLabel);
    }

    @Override
    protected String getOperatorName() {
        return "||";
    }


}
