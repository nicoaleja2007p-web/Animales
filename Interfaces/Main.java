package Interfaces;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<iAnimal> animales = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        String nombre;
        int opc;

        do{
            menu();
            System.out.println("Ingrese una opcion: ");
            opc = Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1:{
                    System.out.println("     GATO    ");
                    System.out.println("Ingrese nombre: ");
                    nombre = sc.nextLine();

                    animales.add(new Gato(nombre));
                }break;

                case 2:{
                    System.out.println("     PERRO    ");
                    System.out.println("Ingrese nombre: ");
                    nombre = sc.nextLine();

                    animales.add(new Perro(nombre));
                }break;

                case 3:{
                    for (iAnimal a : animales) {
                        Animal an = (Animal) a;
                        System.out.println("Nombre: " + an.getNombre() + "\nSonido: " + an.comunicarse());
                    }
                }break;

                case 4:{
                    Iterator<iAnimal> it = animales.iterator();
                    while (it.hasNext()) {
                        iAnimal a = it.next();
                        if (a instanceof Gato) {
                            Animal an = (Animal) a;
                            System.out.println("Nombe: " + an.getNombre() + "\nSonido: " + an.comunicarse());
                        }
                    }
                }break;

                case 5:{
                    for (iAnimal a : animales) {
                        if (a instanceof Perro) {
                            Animal an = (Animal) a;
                            System.out.println("Nombre: " + an.getNombre() + "\nSonido: " + an.comunicarse());
                        }
                    }
                }break;

                case 6:{
                    System.out.println("Gracias por usar el sistea.");
                }break;
            }

        }while(opc != 6);
    }

    public static void menu(){
        System.out.println("1. Ingrese Gato");
        System.out.println("2. Ingrese Perro");
        System.out.println("3. Imprimir Listado");
        System.out.println("4. Mostrar Gato");
        System.out.println("5. Mostrar Perro");
        System.out.println("6. Salir");
    }
}
