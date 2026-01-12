package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;

/**
 * Arithmetic binary operations (+, -, /, ...)
 * 
 * @author gl18
 * @date 01/01/2026
 */
public abstract class AbstractOpArith extends AbstractBinaryExpr {

    public AbstractOpArith(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) throws ContextualError {
        Type type1 = this.getLeftOperand().verifyExpr3(compiler, localEnv, currentClass);
        Type type2 = this.getRightOperand().verifyExpr3(compiler, localEnv, currentClass);
        
        if ((type2.isInt() && type1.isInt()) || (type1.isFloat() && type2.isFloat())){
            this.setType(type1);
            return this.getType();
        }

        if (type1.isInt() && type2.isFloat()){
            ConvFloat convf = new ConvFloat(this.getLeftOperand());
            convf.setType(type2);
            this.setLeftOperand(convf);
            this.setType(type2);
            return this.getType();
        }

        if (type2.isInt() && type1.isFloat()){
            ConvFloat convf = new ConvFloat(this.getRightOperand());
            convf.setType(type1);
            this.setRightOperand(convf);
            this.setType(type1);
            return this.getType();
        }
        
        throw new ContextualError("Les deux types " + type1 + " et " + type2 + " ne sont pas compatibles pour une opération arithmétique", this.getLocation());
    }
}
