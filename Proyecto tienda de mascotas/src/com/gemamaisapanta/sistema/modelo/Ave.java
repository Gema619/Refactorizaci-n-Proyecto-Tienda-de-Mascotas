    package com.gemamaisapanta.sistema.modelo;

    import com.gemamaisapanta.sistema.excepciones.ValidacionException;

    /**
     * Clase que representa un ave, tipo de animal.
     */
    public class Ave extends Animal {
        private String tipo;

            /**
         * Constructor para crear un ave.
         * @param nombre Nombre del ave.
         * @param edad Edad del ave.
         * @param peso Peso del ave.
         * @param tipo Tipo de ave (no vacío).
         * @throws ValidacionException si datos inválidos.
         */

        public Ave(String nombre, int edad, double peso, String tipo) throws ValidacionException {
            super(nombre, edad, peso);
            setTipo(tipo);
        }

        /**
         * Hace el sonido característico del ave.
         */

        @Override
        public void hacerSonido() {
            System.out.println("El ave canta: ¡Pío Pío!");
        }

        /**
         * Muestra la información del ave, incluyendo tipo.
         */

        @Override
        public void mostrarInfo() {
            super.mostrarInfo();
            System.out.println("Tipo de ave: " + tipo);
        }
        /**
         * Obtiene el tipo de ave.
         * @return tipo de ave.
         */

        public String getTipo() { 
            return tipo; }
            
        /**
         * Establece el tipo de ave.
         * @param tipo no puede ser nulo o vacío.
         * @throws IllegalArgumentException si tipo inválido.
         */

        public void setTipo(String tipo) {
            if (tipo == null || tipo.trim().isEmpty()) {
                throw new IllegalArgumentException("El tipo de ave no puede estar vacío.");
            }
            this.tipo = tipo.trim();
        }
    }
