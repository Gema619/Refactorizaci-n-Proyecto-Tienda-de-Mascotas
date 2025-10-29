    package com.gemamaisapanta.sistema.main;

    import com.gemamaisapanta.sistema.modelo.*;
    import com.gemamaisapanta.sistema.excepciones.ValidacionException;

    import java.util.ArrayList;
    import java.util.InputMismatchException;
    import java.util.Scanner;

    /**
     * Clase principal con menú para gestionar animales.
     */
    public class Main {
            /**
         * Método principal que ejecuta el menú y controla el flujo de registro y visualización de mascotas.
         * @param args Argumentos de línea de comandos (no utilizados).
         */
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Animal> listaMascotas = new ArrayList<>();

            int opcion;
            do {
                System.out.println("\n=== MENÚ DE REGISTRO DE MASCOTAS ===");
                System.out.println("1. Registrar Perro");
                System.out.println("2. Registrar Gato");
                System.out.println("3. Registrar Ave");
                System.out.println("4. Registrar Caballo");
                System.out.println("5. Mostrar todas las mascotas");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                try {
                    opcion = sc.nextInt();
                    sc.nextLine(); // limpiar buffer

                    switch (opcion) {
                        case 1 -> registrarPerro(sc, listaMascotas);
                        case 2 -> registrarGato(sc, listaMascotas);
                        case 3 -> registrarAve(sc, listaMascotas);
                        case 4 -> registrarCaballo(sc, listaMascotas);
                        case 5 -> mostrarMascotas(listaMascotas);
                        case 0 -> System.out.println("Saliendo del sistema...");
                        default -> System.out.println("Opción no válida.");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un número.");
                    sc.nextLine(); // limpiar buffer
                    opcion = -1;
                } catch (ValidacionException | IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    opcion = -1;
                } catch (Exception e) {
                    System.out.println("Error inesperado: " + e.getMessage());
                    opcion = -1;
                }

            } while (opcion != 0);

            sc.close();
        }
        /**
         * Registra un nuevo perro en la lista de mascotas.
         * @param sc Scanner para entrada de datos.
         * @param lista Lista donde se almacenan los animales.
         * @throws ValidacionException Si algún dato es inválido.
         */
        private static void registrarPerro(Scanner sc, ArrayList<Animal> lista) throws ValidacionException {
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Edad: "); int edad = sc.nextInt();
            System.out.print("Peso: "); double peso = sc.nextDouble();
            sc.nextLine(); // limpiar buffer
            System.out.print("Raza: "); String raza = sc.nextLine();
            lista.add(new Perro(nombre, edad, peso, raza));
        }
            /**
         * Registra un nuevo gato en la lista de mascotas.
         * @param sc Scanner para entrada de datos.
         * @param lista Lista donde se almacenan los animales.
         * @throws ValidacionException Si algún dato es inválido.
         */

        private static void registrarGato(Scanner sc, ArrayList<Animal> lista) throws ValidacionException {
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Edad: "); int edad = sc.nextInt();
            System.out.print("Peso: "); double peso = sc.nextDouble();
            sc.nextLine();
            System.out.print("Color: "); String color = sc.nextLine();
            lista.add(new Gato(nombre, edad, peso, color));
        }
            /**
         * Registra un nuevo ave en la lista de mascotas.
         * @param sc Scanner para entrada de datos.
         * @param lista Lista donde se almacenan los animales.
         * @throws ValidacionException Si algún dato es inválido.
         */

        private static void registrarAve(Scanner sc, ArrayList<Animal> lista) throws ValidacionException {
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Edad: "); int edad = sc.nextInt();
            System.out.print("Peso: "); double peso = sc.nextDouble();
            sc.nextLine();
            System.out.print("Tipo de ave: "); String tipo = sc.nextLine();
            lista.add(new Ave(nombre, edad, peso, tipo));
        }
        
        /**
         * Registra un nuevo caballo en la lista de mascotas.
         * @param sc Scanner para entrada de datos.
         * @param lista Lista donde se almacenan los animales.
         * @throws ValidacionException Si algún dato es inválido.
         */

        private static void registrarCaballo(Scanner sc, ArrayList<Animal> lista) throws ValidacionException {
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Edad: "); int edad = sc.nextInt();
            System.out.print("Peso: "); double peso = sc.nextDouble();
            sc.nextLine();
            System.out.print("Color del pelaje: "); String color = sc.nextLine();
            lista.add(new Caballo(nombre, edad, peso, color));
        }
        /**
         * Muestra la información completa de todas las mascotas registradas.
         * @param lista Lista de animales a mostrar.
         */
        private static void mostrarMascotas(ArrayList<Animal> lista) {
            System.out.println("\n=== LISTA DE MASCOTAS ===");
            for (Animal a : lista) {
                a.mostrarInfo();
                a.hacerSonido();
                System.out.println("----------------------");
            }
        }
    }
