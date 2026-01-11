package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;
import fr.ensimag.ima.pseudocode.instructions.FLOAT;
import fr.ensimag.ima.pseudocode.GPRegister;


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
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register) {
        //on code l operande dans le registre
        getOperand().codeGenExpr(compiler, register);
        //on convertit l int en float
        compiler.addInstruction(new FLOAT(register, register));
    }

    @Override
    protected String getOperatorName() {
        return "/* conv float */";
    }

}
