package fr.ensimag.deca.codegen;

import fr.ensimag.ima.pseudocode.GPRegister;
import fr.ensimag.ima.pseudocode.Label;
import fr.ensimag.ima.pseudocode.Register;

/**
 * outils utiles à la génération de code
 */
public final class CodegenTools {

    private CodegenTools() {
        // ne pas instancier
    }

    /*   génère des labels   */
    public static class LabelGenerator {
        private int counter = 0;

        public LabelGenerator() {
        }

        /**
         * Crée un nouveau label avec base en préfixe
         */
        public Label newLabel(String base) {
            return new Label(base + "_" + (counter++));
        }
    }

    /**
     * Register manager (sans gestion des collisions).
     */
    public static class RegisterManager {
        private final boolean[] used;
        private final int max;

        /**
         * crée un manager avec jusqu'à 'maxRegisters' registres
         */
        public RegisterManager(int maxRegisters) {
            if (maxRegisters <= 0) {
                throw new IllegalArgumentException("maxRegisters must be > 0");
            }
            this.max = maxRegisters;
            this.used = new boolean[maxRegisters];
            // reserve R0 par défaut
            if (maxRegisters > 0) {
                used[0] = true;
            }
        }

        /**
         * alloue un registre GP. RuntimeException s'il n'y en a plus.
         */
        public GPRegister alloc() {
            for (int i = 1; i < max; i++) {
                if (!used[i]) {
                    used[i] = true;
                    return Register.getR(i);
                }
            }
            throw new RuntimeException("No more registers available");
        }

        /**
         * libère les registres précédemment alloués
         */
        public void free(GPRegister r) {
            int n = r.getNumber();
            if (n <= 0 || n >= max) {
                throw new IllegalArgumentException("Invalid register to free: " + r);
            }
            used[n] = false;
        }

        /**
         * Reset toutes les allocations (sauf R0).
         */
        public void reset() {
            for (int i = 0; i < max; i++) {
                used[i] = false;
            }
            if (max > 0) used[0] = true;
        }
    }

}
