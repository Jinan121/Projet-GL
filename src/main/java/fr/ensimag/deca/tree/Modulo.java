package fr.ensimag.deca.tree;

import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.codegen.RegisterController;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.Type;
import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Label;
import fr.ensimag.ima.pseudocode.Register;
import fr.ensimag.ima.pseudocode.instructions.BOV;
import fr.ensimag.ima.pseudocode.instructions.LOAD;
import fr.ensimag.ima.pseudocode.instructions.POP;
import fr.ensimag.ima.pseudocode.instructions.PUSH;
import fr.ensimag.ima.pseudocode.instructions.REM;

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

    @Override
    protected void codeGenExpr(DecacCompiler compiler, GPRegister register){

        Label labeldivbyzero=new Label("modul_by_zero");
        //on cree le champs controlleur de registre
        RegisterController registerController = compiler.getRegisterController();

        // mettre la valeur d'operande gauche dans register
        getLeftOperand().codeGenExpr(compiler, register);

        //pour l operande de droite on cherche un registre libre
        GPRegister freeReg = registerController.getFreeRegister(); 

        if (freeReg!= null){
            getRightOperand().codeGenExpr(compiler, freeReg);
            compiler.addInstruction(new REM(freeReg , register));
            compiler.addInstruction(new BOV(labeldivbyzero));
            //on libere le registre qu on vient d utiliser
            registerController.releaseRegister();
        }else{
            compiler.addInstruction(new PUSH(register));
            //mettre la valeur de l operande de droite dans le registre register
            getRightOperand().codeGenExpr(compiler, register);
            //mettre l operande de gauche dans R1
            compiler.addInstruction(new POP(Register.R1));
            //on passe maintenant a la multiplication 
            compiler.addInstruction(new REM( register , Register.R1));
            compiler.addInstruction(new BOV(labeldivbyzero));
            //placer le resultat dans register
            compiler.addInstruction(new LOAD(Register.R1, register));
            
    }
}

}
