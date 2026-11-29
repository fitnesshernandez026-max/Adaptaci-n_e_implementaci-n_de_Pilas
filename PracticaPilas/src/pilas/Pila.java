/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package pilas;

/**
 * Clase que administra una estructura de datos tipo pila.
 * Controla el tope y la cantidad de elementos almacenados.
 *
 * @author Tu nombre
 */
public class Pila {

    // Atributos de la pila
    private Nodo tope;
    private int tamanio;

    /**
     * Constructor de la pila.
     * Inicializa la pila sin elementos.
     */
    public Pila() {
        tope = null;
        tamanio = 0;
    }

    /**
     * Comprueba si la pila se encuentra vacia.
     *
     * @return true si esta vacia, false si contiene elementos
     */
    public boolean isEmpty() {
        return tope == null;
    }

    /**
     * Obtiene la cantidad de elementos de la pila.
     *
     * @return cantidad de elementos almacenados
     */
    // ocupamos al principio getTamanio pero hicimos los cambios a size solo que lo quito para que no 
    //hacer metodos repetidos
    /*  public int getTamanio() {
        return tamanio;
    }
    */
    
    /**
     * Obtiene la cantidad de elementos almacenados en la pila.
     *
     * @return cantidad de elementos
     */
    public int size() {
        return tamanio;
    }


    /**
     * Inserta un nuevo elemento en la cima de la pila.
     *
     * @param dato valor que se desea insertar
     */
    public void push(int dato) {

        // Creamos un nuevo nodo con el dato recibido
        Nodo nuevo = new Nodo(dato);

        // Conectamos el nuevo nodo con el antiguo tope
        nuevo.setSiguiente(tope);

        // El nuevo nodo se convierte en el tope
        tope = nuevo;

        // Aumentamos la cantidad de elementos
        tamanio++;
    }
    
    
    /**
     * Elimina el elemento que se encuentra en la cima de la pila.
     *
     * @return dato del nodo eliminado
     * @throws IllegalStateException si la pila esta vacia
     */
    public int pop() {

        // Verificamos que la pila no este vacia
        if (isEmpty()) {
            throw new IllegalStateException("La pila esta vacia");
        }

        // Guardamos el dato del nodo que vamos a eliminar
        int datoEliminado = tope.getDato();

        // El siguiente nodo se convierte en el nuevo tope
        tope = tope.getSiguiente();

        // Disminuimos la cantidad de elementos
        tamanio--;

        // Devolvemos el dato eliminado
        return datoEliminado;
    }
        
    /**
     * Consulta el elemento que se encuentra en la cima
     * sin eliminarlo de la pila.
     *
     * @return dato que contiene el nodo del tope
     * @throws IllegalStateException si la pila esta vacia
     */
    public int peek() {

        // Verificamos que la pila tenga elementos
        if (isEmpty()) {
            throw new IllegalStateException("La pila esta vacia");
        }

        // Devolvemos el dato que contiene el nodo del tope
        return tope.getDato();
    }


}
