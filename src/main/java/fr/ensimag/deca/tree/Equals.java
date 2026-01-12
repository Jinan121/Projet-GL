package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.codegen.RegisterController;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.SEQ;
import fr.ensimag.ima.pseudocode.instructions.ADD;
import fr.ensimag.ima.pseudocode.instructions.CMP;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.POP;

/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class Equals extends AbstractOpExactCmp {

    public Equals(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register)
    {

        //mettre l operande de gauche dans le registre register
        getLeftOperand().codeGenExpr(compiler, register);

        //on cree le champs controlleur de registre
        RegisterController registerController = compiler.getRegisterController();

        //pour l operande de droite on cherche un registre libre
        GPRegister freeReg = registerController.getFreeRegister(); 

        if (freeReg!= null){
            getRightOperand().codeGenExpr(compiler, freeReg);
            compiler.addInstruction(new CMP(freeReg, register));
            compiler.addInstruction(new SEQ(register));
            //on libere le registre qu on vient d utiliser
            registerController.releaseRegister();
        }else{
            //on push la gauche sur la pile 
            compiler.addInstruction(new PUSH(register));

            //mettre l operande de droite dans register
            getRightOperand().codeGenExpr(compiler, register);

            //on met l operande de gauche dans R1
            compiler.addInstruction(new POP(Register.R1));

            compiler.addInstruction(new CMP( register, Register.R1));

 

            compiler.addInstruction(new SEQ(register));

        }


    }

    @Override
    protected String getOperatorName() {
        return "==";
    }    
    
}
