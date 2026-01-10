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
public class Modulo extends AbstractOpArith {

    public Modulo(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) throws ContextualError {
                Type type1 = this.getLeftOperand().verifyExpr3(compiler, localEnv, currentClass);
                Type type2 = this.getRightOperand().verifyExpr3(compiler, localEnv, currentClass);        
                if (type2.isInt() && type1.isInt()){
                    this.setType(type1);
                    return this.getType();
                }
                
                throw new ContextualError("Les deux opérandes doivent être des entiers", this.getLocation());
            
    }


    @Override
    protected String getOperatorName() {
        return "%";
    }

}
