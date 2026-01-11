package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Label;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.BEQ;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.BRA;


/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class And extends AbstractOpBool {

    public And(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        Label endLabel = new Label("and_end_" + compiler.getLabelCounter());
        Label falseLabel = new Label("and_false_" + compiler.getLabelCounter());

        getLeftOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new CMP(0, register));

        compiler.addInstruction(new BEQ(falseLabel));

        getRightOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new BRA(endLabel));

        compiler.addLabel(falseLabel);

        compiler.addInstruction(new LOAD(0, register));

        compiler.addLabel(endLabel);
    }

    @Override
    protected String getOperatorName() {
        return "&&";
    }


}
