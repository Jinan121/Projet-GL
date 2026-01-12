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
public abstract class AbstractOpCmp extends AbstractBinaryExpr {

    public AbstractOpCmp(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) throws ContextualError {
            Type type1 = this.getLeftOperand().verifyExpr3(compiler, localEnv, currentClass);
            Type type2 = this.getRightOperand().verifyExpr3(compiler, localEnv, currentClass);        
            Type boolType = compiler.environmentType.BOOLEAN;

            if ((type2.isInt() && type1.isInt()) || (type1.isFloat() && type2.isFloat())){
                this.setType(boolType);
                return this.getType();
            }

            if ((type2.isInt() && type1.isFloat())){
                this.setRightOperand(new ConvFloat(this.getRightOperand()));
                this.getRightOperand().verifyExpr3(compiler, localEnv, currentClass);  
                this.setType(boolType);
                return this.getType();
            }

            if ((type1.isInt() && type2.isFloat())){
                this.setLeftOperand(new ConvFloat(this.getLeftOperand()));
                this.getLeftOperand().verifyExpr3(compiler, localEnv, currentClass); 
                this.setType(boolType);
                return this.getType();
            }
            if (this.getOperatorName().equals("==")||this.getOperatorName().equals("!=")){
               if (type1.isBoolean() && type2.isBoolean()){
                this.setType(boolType);
               return this.getType();
               } 
               throw new ContextualError("Les deux opérandes doivent être booléennes", this.getLocation());
            }
            throw new ContextualError("Les deux types ne sont pas comparables", this.getLocation());
    }


}
