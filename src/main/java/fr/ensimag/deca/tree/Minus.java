package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.codegen.RegisterController;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.ADD;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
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
        int nbrRegistresMax = compiler.getCompilerOptions().getRegisterNumber();

        //on cree le champs controlleur de registre
        RegisterController registerController = compiler.getRegisterController();

        // mettre la valeur d'operande gauche dans register
        getLeftOperand().codeGenExpr(compiler, register);

        //pour l operande de droite on cherche un registre libre
        GPRegister freeReg = registerController.getFreeRegister(); 

        if (freeReg!= null){
            getRightOperand().codeGenExpr(compiler, freeReg);
            compiler.addInstruction(new SUB(freeReg , register));
            //on libere le registre qu on vient d utiliser
            registerController.releaseRegister();
        }else{
            compiler.addInstruction(new PUSH(register));
            //mettre la valeur de l operande de gauche dans le registre register
            getRightOperand().codeGenExpr(compiler, register);
            //mettre l operande de gauche dans R1
            compiler.addInstruction(new POP(Register.R1));
            //on passe maintenant a l addition 
            compiler.addInstruction(new SUB( register, Register.R1));
            //on place le resultat dans register
            compiler.addInstruction(new LOAD(Register.R1, register));

        }
    }

    @Override
    protected String getOperatorName() {
        return "-";
    }
    
}
