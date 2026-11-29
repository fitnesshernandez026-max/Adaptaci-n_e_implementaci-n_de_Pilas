/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package pilas;

/**
 * Clase para probar el funcionamiento de la pila.
 *
 * @author Daniel 
 */
public class PruebaPila {

    public static void main(String[] args) {

        // Creamos un objeto de tipo Pila
        Pila pila = new Pila();

        // Comprobamos si la pila esta vacia
        System.out.println("¿La pila esta vacia? " + pila.isEmpty());

        // Insertamos tres elementos en la pila
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("\nElementos insertados: 10, 20 y 30");

        // Mostramos la cantidad de elementos
        System.out.println("Tamaño actual: " + pila.size());

        // Consultamos el elemento que esta en el tope
        System.out.println("Elemento en el tope: " + pila.peek());

        // Eliminamos el elemento que esta en el tope
        System.out.println("Elemento eliminado: " + pila.pop());

        // Consultamos el nuevo elemento del tope
        System.out.println("Nuevo elemento en el tope: " + pila.peek());

        // Mostramos el tamaño despues de eliminar
        System.out.println("Tamaño actual: " + pila.size());

        // Eliminamos los elementos restantes
        System.out.println("\nEliminando los elementos restantes:");
        System.out.println(pila.pop());
        System.out.println(pila.pop());

        // Comprobamos si la pila quedo vacia
        System.out.println("\n¿La pila esta vacia? " + pila.isEmpty());
        System.out.println("Tamaño final: " + pila.size());
        
        
        // Intentamos eliminar un elemento de una pila vacia
        try {
            pila.pop();
        } catch (IllegalStateException error) {
            System.out.println("Error controlado: " + error.getMessage());
        }

        // Intentamos consultar el tope de una pila vacia
        try {
            pila.peek();
        } catch (IllegalStateException error) {
            System.out.println("Error controlado: " + error.getMessage());
        }

    }
    
    
}
