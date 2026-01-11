package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;

/**
 * Conversion of an int into a float. Used for implicit conversions.
 * 
 * @author gl18
 * @date 01/01/2026
 */
public class ConvFloat extends AbstractUnaryExpr {
    public ConvFloat(AbstractExpr operand) {
        super(operand);
    }

    @Override
    public Type verifyExpr3(DecacCompiler compiler, EnvironmentExp localEnv,
            ClassDefinition currentClass) {
                Type floatType = compiler.environmentType.FLOAT;
                this.setType(floatType);
                return floatType;  
    }


    @Override
    protected String getOperatorName() {
        return "/* conv float */";
    }

}
