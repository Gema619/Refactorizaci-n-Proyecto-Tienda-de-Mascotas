    package com.gemamaisapanta.sistema.excepciones;

    /**
     * Excepción checked para validaciones del dominio.
     */

    public class ValidacionException extends Exception {
        /**
         * Constructor que recibe el mensaje de excepción.
         * @param mensaje Mensaje descriptivo del error.
         */ 
        public ValidacionException(String mensaje) {
            super(mensaje);
        }
    }
