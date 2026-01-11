package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.instructions.OPP;

/**
 * @author gl18
 * @date 01/01/2026
 */
public class UnaryMinus extends AbstractUnaryExpr {

    public UnaryMinus(AbstractExpr operand) {
        super(operand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) throws ContextualError {
        Type typeOperand = this.getOperand().verifyExpr3(compiler, localEnv, currentClass);
        if (typeOperand.isInt()||typeOperand.isFloat()){
            this.setType(typeOperand);
            return this.getType();
        }
        throw new ContextualError("L'opérande doit être de type int ou float", this.getLocation());
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        getOperand().codeGenExpr(compiler, register);

        compiler.addInstruction(new OPP(register, register));
    }

    @Override
    protected String getOperatorName() {
        return "-";
    }

}
