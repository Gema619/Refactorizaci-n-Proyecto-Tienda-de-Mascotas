    package com.gemamaisapanta.sistema.modelo;

    import com.gemamaisapanta.sistema.excepciones.ValidacionException;
    /**
     * Clase abstracta que representa un animal genérico en la tienda de mascotas.
     */
    public abstract class Animal {
        private String nombre;
        private int edad;
        private double peso;
        private final String idInterno;
        private static int contadorAnimales = 0;

            /**
         * Constructor que crea un animal con nombre, edad y peso.
         * @param nombre Nombre del animal.
         * @param edad Edad del animal.
         * @param peso Peso del animal.
         * @throws ValidacionException Si los datos son inválidos.
         */

        public Animal(String nombre, int edad, double peso) throws ValidacionException {
            contadorAnimales++;
            this.idInterno = "ANI-" + contadorAnimales;
            setNombre(nombre);
            setEdad(edad);
            setPeso(peso);
        }

        /**
         * Método protegido que devuelve el id interno, solo accesible por clases hijas.
         * @return ID interno del animal.
         */
    
        protected String generarIDInterno() {
            return idInterno;
        }
        /**
         * Devuelve la cantidad total de animales creados.
         * @return contador estático de animales.
         */
        
        public static int getContadorAnimales() {
            return contadorAnimales;
        }

        /**
         * Método abstracto que cada animal implementa para hacer su sonido característico.
         */

        public abstract void hacerSonido();

        /**
         * Muestra información básica del animal (id, nombre, edad, peso).
         */

        public void mostrarInfo() {
            System.out.printf("ID: %s | Nombre: %s | Edad: %d | Peso: %.2f%n", idInterno, nombre, edad, peso);
        }

        /**
         * Obtiene el nombre del animal.
         * @return nombre del animal.
         */

        public String getNombre() { return nombre; }

            /**
         * Establece el nombre del animal.
         * @param nombre Nombre no puede ser nulo ni vacío.
         * @throws IllegalArgumentException si nombre inválido.
         */

        public void setNombre(String nombre) {
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacío.");
            }
            this.nombre = nombre.trim();
        }

        /**
         * Obtiene la edad del animal.
         * @return edad en años.
         */

        public int getEdad() { 
            return edad; }

        /**
         * Establece la edad del animal.
         * @param edad valor entre 0 y 100.
         * @throws ValidacionException si edad inválida.
         */

        public void setEdad(int edad) throws ValidacionException {
            if (edad < 0 || edad > 100) throw new ValidacionException("Edad inválida.");
            this.edad = edad;
        }
        /**
         * Obtiene el peso del animal.
         * @return peso en kilogramos.
         */
        
        public double getPeso() { 
            return peso; }

            
        /**
         * Establece el peso del animal.
         * @param peso valor mayor que 0 y menor que 2000.
         * @throws ValidacionException si peso inválido.
         */
        public void setPeso(double peso) throws ValidacionException {
            if (peso <= 0 || peso > 2000) throw new ValidacionException("Peso inválido.");
            this.peso = peso;
        }
    }

