/**
 * Utilities used for IMA code generation.
 *
 * The code generation itself is implement as methods of the {@link fr.ensimag.deca.tree.Tree}
 * class.
 *
 * @author gl18
 * @date 01/01/2026
 */
package fr.ensimag.deca.codegen;


import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Register;

public class RegisterController {
    private int nbrRegistresMax;
    private int nbrRegister = 2; 

    //renvoie le nombre max de registres qu on a a notre disposition
    public RegisterController(int max) {
        this.nbrRegistresMax = max;
    }

    //retourne un registre libre pour nos instructions 
    public GPRegister getFreeRegister() {
        // Logique pour retourner R2, puis R3, etc.
        // Et lever une erreur ou gérer le PUSH si on dépasse nbrRegistresMax
        if (nbrRegister < nbrRegistresMax) {
            nbrRegister ++;
            return Register.getR(nbrRegister);
        }
        return null;
    }
    //apres avoir utilise un registre on peut le liberer
    public void releaseRegister() {
        if (nbrRegister > 2) {
            nbrRegister--;
        }
    }

}


