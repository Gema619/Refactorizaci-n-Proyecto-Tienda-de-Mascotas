    package com.gemamaisapanta.sistema.modelo;

    import com.gemamaisapanta.sistema.excepciones.ValidacionException;

    /**
     * Clase que representa un gato.
     */

    public class Gato extends Animal {
        private String color;

        /**
         * Constructor para crear un gato.
         * @param nombre Nombre del gato.
         * @param edad Edad del gato.
         * @param peso Peso del gato.
         * @param color Color del gato (no vacío).
         * @throws ValidacionException si datos inválidos.
         */

        public Gato(String nombre, int edad, double peso, String color) throws ValidacionException {
            super(nombre, edad, peso);
            setColor(color);
        }

        /**
         * Hace el sonido característico del gato.
         */

        @Override
        public void hacerSonido() {
            System.out.println("El gato maúlla: ¡Miau Miau!");
        }

        /**
         * Muestra la información del gato, incluyendo color.
         */

        @Override
        public void mostrarInfo() {
            super.mostrarInfo();
            System.out.println("Color: " + color);
        }
        /**
         * Obtiene el color del gato.
         * @return color.
         */
        public String getColor() { 
            return color; }

            /**
         * Establece el color del gato.
         * @param color no puede ser nulo o vacío.
         * @throws IllegalArgumentException si color inválido.
         */  
        public void setColor(String color) {
            if (color == null || color.trim().isEmpty()) {
                throw new IllegalArgumentException("El color no puede estar vacío.");
            }
            this.color = color.trim();
        }
    }
