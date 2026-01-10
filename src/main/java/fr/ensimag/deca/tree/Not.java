package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;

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
    protected String getOperatorName() {
        return "!";
    }
}
