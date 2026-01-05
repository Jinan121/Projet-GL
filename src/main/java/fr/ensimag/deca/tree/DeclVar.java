package fr.ensimag.deca.tree;

import fr.ensimag.deca.context.Type;
import fr.ensimag.deca.DecacCompiler;
import fr.ensimag.deca.context.ClassDefinition;
import fr.ensimag.deca.context.ContextualError;
import fr.ensimag.deca.context.EnvironmentExp;
import fr.ensimag.deca.context.ExpDefinition;
import fr.ensimag.deca.tools.IndentPrintStream;
// C'est moi qui est ajoute la ligne suivante
import fr.ensimag.deca.tools.SymbolTable.Symbol;
import fr.ensimag.deca.context.VariableDefinition;//
import java.io.PrintStream;
import org.apache.commons.lang.Validate;

/**
 * @author gl18
 * @date 01/01/2026
 */
public class DeclVar extends AbstractDeclVar {

    
    final private AbstractIdentifier type;
    final private AbstractIdentifier varName;
    final private AbstractInitialization initialization;

    public DeclVar(AbstractIdentifier type, AbstractIdentifier varName, AbstractInitialization initialization) {
        Validate.notNull(type);
        Validate.notNull(varName);
        Validate.notNull(initialization);
        this.type = type;
        this.varName = varName;
        this.initialization = initialization;
    }

    @Override
    protected void verifyDeclVar3(DecacCompiler compiler,
            EnvironmentExp localEnv, ClassDefinition currentClass)
            throws ContextualError {
                Type typeReturn = this.type.verifyType(compiler);
                //Ajouter la condition typereturn != void
                if (typeReturn.isVoid()){
                    throw new ContextualError("La variable " + varName.getName() + " ne peut pas être de type void", this.getLocation());
                }
                Symbol nameReturn = this.varName.getName();
                this.initialization.verifyInitialization3(compiler,typeReturn,localEnv,currentClass);
                //Ajouter la definition name -> (var,type) à localEnv 
                ExpDefinition def = new VariableDefinition(typeReturn, this.getLocation());
                try {
                    localEnv.declare(nameReturn, def);
                } catch (EnvironmentExp.DoubleDefException doubleDef) {
                    throw new ContextualError("La variable " + nameReturn +" est déja déclarée", this.getLocation());
                }
                varName.setDefinition(def);
    }

    
    @Override
    public void decompile(IndentPrintStream s) {
        throw new UnsupportedOperationException("not yet implemented");
    }

    @Override
    protected
    void iterChildren(TreeFunction f) {
        type.iter(f);
        varName.iter(f);
        initialization.iter(f);
    }
    
    @Override
    protected void prettyPrintChildren(PrintStream s, String prefix) {
        type.prettyPrint(s, prefix, false);
        varName.prettyPrint(s, prefix, false);
        initialization.prettyPrint(s, prefix, true);
    }
}
