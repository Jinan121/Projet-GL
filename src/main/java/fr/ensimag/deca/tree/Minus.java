package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.SUB;


/**
 * @author gl18
 * @date 01/01/2026
 */
public class Minus extends AbstractOpArith {
    public Minus(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

     @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {
        // mettre la valeur d'operande gauche dans register
        getLeftOperand().codeGenExpr(compiler, register);

        // mettre temporairement dans la pile pour eviter son overwrite
        compiler.addInstruction(new PUSH(register));

        // mettre la valeur d'operande droit dans R0
        getRightOperand().codeGenExpr(compiler, Register.R0);

        // restaurer l'operande gauche du pile vers register
        compiler.addInstruction(new POP(register));

        // effectuer la soustraction, le resultat sera place dans register
        compiler.addInstruction(new SUB(Register.R0, register));
    }


    @Override
    protected String getOperatorName() {
        return "-";
    }
    
}
