package fr.ensimag.ima.pseudocode.instructions;

import fr.ensimag.ima.pseudocode.ImmediateString;
import fr.ensimag.ima.pseudocode.UnaryInstruction;
import fr.ensimag.ima.pseudocode.Operand;

/**
 * @author Ensimag
 * @date 01/01/2026
 */
public class WSTR extends UnaryInstruction {
    public WSTR(ImmediateString op) {
        super(op);
    }
    
    public WSTR(String message) {
        super(new ImmediateString(message));
    }

    /**
     * Crée une instruction WSTR qui print le string dont l'address/opérande est donnée.
     * Accepte les registres ou autres operandes (comme un label faisant référence a un string).
     */
    public WSTR(Operand op) {
        super(op);
    }
    
}
