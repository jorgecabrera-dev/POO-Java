package creacionobjetos;

import java.util.Scanner;

/**
 *
 * @author pv-alumno
 */
public class CreacionObjetos {
static Scanner scan = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
//        creaAuto();
//        creaExterior();
//        creaCelular();
//        creaPC();
    }
    
    public static void menu(){
        
        int op = 0;
        while (op != 4){
      
        System.out.println("""
                Que desea crear?
                1. Auto
                2. Celular
                3. PC
                4. Salir
                """);
                
        op = scan.nextInt();
        switch (op){
            case 1:
                creaAuto();
                break;
            case 2:
                creaCelular();
                break;
            case 3:
                creaPC();
                break;
            case 4:
                System.out.println("Volviendo al menu principal");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
    
    public static void creaSaludo(){
        System.out.println("Ingrese un nombre: ");
        String nombre = scan.next();
        System.out.println("Hola " + nombre);
    }
    
    public static void creaAuto(){
        System.out.println("Ingrese la marca: ");
        String marca = scan.next();
        
        System.out.println("Ingrese el modelo: ");
        String modelo = scan.next();
        
        System.out.println("Ingrese el anio: ");
        int anio = scan.nextInt();
        
        Auto auto1 = new Auto(marca, modelo, anio);
        
        System.out.println(auto1 + " agregado correctamente");
        
    }
    
    public static void creaCelular(){
        System.out.println("Ingrese la marca: ");
        String marca = scan.next();
        
        System.out.println("Ingrese el modelo: ");
        String modelo = scan.next();
        
        System.out.println("Ingrese el precio: ");
        double precio = scan.nextDouble();
        
        Celular celu1 = new Celular(marca, modelo, precio);
        
        System.out.println(celu1 + " agregado correctamente");
    }
    
    public static void creaPC(){
        System.out.println("Ingrese la cantidad de RAM: ");
        int cantRam = scan.nextInt();
        
        System.out.println("Ingrese la GPU: ");
        String gpu = scan.next();
        
        System.out.println("Ingrese el CPU: ");
        String cpu = scan.next();
        
        PC pc1 = new PC(cantRam, gpu, cpu);
        
        System.out.println(pc1 + " agregado correctamente");
    }
    
    public static void creaSUV(){
        System.out.println("Ingrese la marca: ");
        String marca = scan.next();
        
        System.out.println("Ingrese el modelo: ");
        String modelo = scan.next();
        
        System.out.println("Ingrese el anio: ");
        int anio = scan.nextInt();
        
        System.out.println("Ingrese la capacidad de la maleta: ");
        int capMaleta = scan.nextInt();
        
        SUV auto1 = new SUV(capMaleta, marca, modelo, anio);
        
        System.out.println(auto1 + " agregado correctamente"); 
    }
    
    public static void creaExterior(){
        System.out.println("Ingrese el color: ");
        String color = scan.next();
        
        Exterior color1 = new Exterior(color);
        
        System.out.println(color1 + " agregado correctamente");
    }
}
