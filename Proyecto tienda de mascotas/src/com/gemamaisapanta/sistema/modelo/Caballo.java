    package com.gemamaisapanta.sistema.modelo;

    import com.gemamaisapanta.sistema.excepciones.ValidacionException;


    /**
     * Clase que representa un caballo.
     */

    public class Caballo extends Animal {
        private String colorPelaje;

            /**
         * Constructor para crear un caballo.
         * @param nombre Nombre del caballo.
         * @param edad Edad del caballo.
         * @param peso Peso del caballo.
         * @param colorPelaje Color del pelaje (no vacío).
         * @throws ValidacionException si datos inválidos.
         */

        public Caballo(String nombre, int edad, double peso, String colorPelaje) throws ValidacionException {
            super(nombre, edad, peso);
            setColorPelaje(colorPelaje);
        }

            /**
         * Hace el sonido característico del caballo.
         */

        @Override
        public void hacerSonido() {
            System.out.println("El caballo relincha: ¡Hiiiii!");
        }

        /**
         * Muestra información del caballo, incluyendo el color del pelaje.
         */

        @Override
        public void mostrarInfo() {
            super.mostrarInfo();
            System.out.println("Color del pelaje: " + colorPelaje);
        }

        /**
         * Obtiene el color del pelaje.
         * @return color del pelaje.
         */
        public String getColorPelaje() { 
            return colorPelaje; }

        /**
         * Establece el color del pelaje.
         * @param colorPelaje no puede ser nulo o vacío.
         * @throws IllegalArgumentException si valor inválido.
         */
        public void setColorPelaje(String colorPelaje) {
            if (colorPelaje == null || colorPelaje.trim().isEmpty()) {
                throw new IllegalArgumentException("El color del pelaje no puede estar vacío.");
            }
            this.colorPelaje = colorPelaje.trim();
        }
    }

