package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.SEQ;

/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class Not extends AbstractUnaryExpr {

    public Not(AbstractExpr operand) {
        super(operand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) throws ContextualError {
                Type typeOperand = this.getOperand().verifyExpr3(compiler, localEnv, currentClass);
                if (typeOperand.isBoolean()){
                    this.setType(typeOperand);
                    return this.getType();
                }
                throw new ContextualError("L'opérande doit être de type boolean", this.getLocation());
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        getOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new CMP(0, register));

        // SEQ met 1 dans register si register == 0
        compiler.addInstruction(new SEQ(register));
    }

    @Override
    protected String getOperatorName() {
        return "!";
    }
}
