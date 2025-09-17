
import java.util.HashSet;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Emanuel
 */
public class TP_INTRO_POO {

        private static Scanner scan = new Scanner(System.in);
    
    public static void main(String[] args) {
            
        int opcion;

        do {
            System.out.println("\n=== MENÚ DE EJERCICIOS ===");
            System.out.println("1. Estudiante");
            System.out.println("2. Mascota");
            System.out.println("3. Libro");
            System.out.println("4. Gallina");
            System.out.println("5. Nave espacial");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = Integer.parseInt(scan.nextLine());

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 0);
        scan.close();
    }
    
    public static void ejercicio1(){
        Estudiante estudiante = new Estudiante("Juan", "Gimenez", "5to A", 10);
        estudiante.mostrarInfo();
        estudiante.subirCalificacion(5);
        estudiante.bajarCalificacion(5);
        estudiante.bajarCalificacion(5);
        estudiante.bajarCalificacion(10);
        estudiante.subirCalificacion(5);
    }
    
    public static void ejercicio2(){
        Mascota mascota = new Mascota("Toby","Labrador", 10);
        mascota.mostrarInfo();
        mascota.cumplirAnios();
        mascota.cumplirAnios();
        mascota.cumplirAnios();
        mascota.cumplirAnios();
    }
    
    public static void ejercicio3(){
        Libro libro = new Libro("Título del Libro", "Autor del Libro");
        libro.mostrarInfo();
        libro.setY(0);
        libro.setY(-10);
        libro.setY(1950);
        libro.mostrarInfo();
    }
    
    public static void ejercicio4(){
        Gallina gallina = new Gallina(24);
        gallina.mostrarEstado();
        gallina.ponerHuevo();
        gallina.envejecer();
    }
    
    public static void ejercicio5(){
        NaveEspacial nave = new NaveEspacial("Yellow Submarine1", 40, 50);
        
        nave.mostrarEstado();
        
        nave.avanzar(50);
        
        nave.recargarCombustible(10);
        
        nave.mostrarEstado();
        
        nave.avanzar(50);
        
        nave.mostrarEstado();
        
        nave.recargarCombustible(50);
        
        nave.despegar();
        nave.mostrarEstado();
        
        nave.recargarCombustible(50);
        nave.mostrarEstado();
    }
}
