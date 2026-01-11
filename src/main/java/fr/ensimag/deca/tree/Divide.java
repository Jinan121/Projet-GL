package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.codegen.RegisterController;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Label;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.DIV;
import fr.ensimag.ima.pseudocode.instructions.ERROR;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.MUL;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.QUO;
import fr.ensimag.ima.pseudocode.instructions.BOV;

/**
 *
 * @author gl18
 * @date 01/01/2026
 */
public class Divide extends AbstractOpArith {
    public Divide(AbstractExpr leftOperand, AbstractExpr rightOperand) {
        super(leftOperand, rightOperand);
    }


    @Override
    protected String getOperatorName() {
        return "/";
    }


    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register){   
        
        
        if(getLeftOperand().getType().isFloat() || getRightOperand().getType().isFloat()){
            Label labeldivbyzero=new Label("div_by_zero");
            //on cree le champs controlleur de registre
            RegisterController registerController = compiler.getRegisterController();

            // mettre la valeur d'operande gauche dans register
            getLeftOperand().codeGenExpr(compiler, register);

            //pour l operande de droite on cherche un registre libre
            GPRegister freeReg = registerController.getFreeRegister(); 

            if (freeReg!= null){
                getRightOperand().codeGenExpr(compiler, freeReg);
                compiler.addInstruction(new DIV(freeReg , register));
                compiler.addInstruction(new BOV(labeldivbyzero));
                //on libere le registre qu on vient d utiliser
                registerController.releaseRegister();
            }else{
                compiler.addInstruction(new PUSH(register));
                //mettre la valeur de l operande de gauche dans le registre register
                getRightOperand().codeGenExpr(compiler, register);
                //mettre l operande de gauche dans R1
                compiler.addInstruction(new POP(Register.R1));
                //on passe maintenant a la multiplication 
                compiler.addInstruction(new DIV(register, Register.R1));
                compiler.addInstruction(new BOV(labeldivbyzero));
                //placer le resultat dans register
                compiler.addInstruction(new LOAD(Register.R1, register));
            
            }
        }else{
        Label labeldivbyzero=new Label("div_by_zero");
        //on cree le champs controlleur de registre
        RegisterController registerController = compiler.getRegisterController();

        // mettre la valeur d'operande gauche dans register
        getLeftOperand().codeGenExpr(compiler, register);

        //pour l operande de droite on cherche un registre libre
        GPRegister freeReg = registerController.getFreeRegister(); 

        if (freeReg!= null){
            getRightOperand().codeGenExpr(compiler, freeReg);
            compiler.addInstruction(new QUO(freeReg , register));
            compiler.addInstruction(new BOV(labeldivbyzero));
            //on libere le registre qu on vient d utiliser
            registerController.releaseRegister();
        }else{
            compiler.addInstruction(new PUSH(register));
            //mettre la valeur de l operande de gauche dans le registre register
            getRightOperand().codeGenExpr(compiler, register);
            //mettre l operande de gauche dans R1
            compiler.addInstruction(new POP(Register.R1));
            //on passe maintenant a la multiplication 
            compiler.addInstruction(new QUO( register , Register.R1));
            compiler.addInstruction(new BOV(labeldivbyzero));
            //placer le resultat dans register
            compiler.addInstruction(new LOAD(Register.R1, register));
            
    }
}
    }




}
