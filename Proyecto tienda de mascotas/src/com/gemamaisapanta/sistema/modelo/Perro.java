    package com.gemamaisapanta.sistema.modelo;

    import com.gemamaisapanta.sistema.excepciones.ValidacionException;

    /**
     * Clase que representa un perro.
     */

    public class Perro extends Animal {
        private String raza;

            /**
         * Constructor para crear un perro.
         * @param nombre Nombre del perro.
         * @param edad Edad del perro.
         * @param peso Peso del perro.
         * @param raza Raza del perro (no vacía).
         * @throws ValidacionException si datos inválidos.
         */

        public Perro(String nombre, int edad, double peso, String raza) throws ValidacionException {
            super(nombre, edad, peso);
            setRaza(raza);
        }

            /**
         * Hace el sonido característico del perro.
         */
        @Override
        public void hacerSonido() {
            System.out.println("El perro ladra: ¡Guau Guau!");
        }
        /**
         * Muestra la información del perro, incluyendo su raza.
         */

        @Override
        public void mostrarInfo() {
            super.mostrarInfo();
            System.out.println("Raza: " + raza);
        }

        /**
         * Obtiene la raza del perro.
         * @return raza.
         */

        public String getRaza() { 
            return raza; }

                /**
         * Establece la raza del perro.
         * @param raza no puede ser nula ni vacía.
         * @throws IllegalArgumentException si raza inválida.
         */
        
        public void setRaza(String raza) {
            if (raza == null || raza.trim().isEmpty()) {
                throw new IllegalArgumentException("La raza no puede estar vacía.");
            }
            this.raza = raza.trim();
        }
    }
