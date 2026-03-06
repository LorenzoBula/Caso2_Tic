public class SimuladorMemoria {
    // Debo entender muy bien como traducir las coordenadas de un espacio bidimensional, como lo es 
    // la memoria, a un espacio unidimensional, como lo es un arreglo.

    //Orden almacenado de las matrices: Matriz1, Matriz2, Matriz3
    //Cada numero entero dentro de una matriz ocupa 4 bytes de memoria.
    // Posicion de un numero entero de la matriz en un arreglo unidimensional: (fila * numeroColumnas + columna) * 4
    // No todas las matrices empiezan en el byte 0, por lo que se debe considerar el desplazamiento de cada matriz en el arreglo unidimensional.
    //(NF1 * NC1 * 4) es la ecuacion para calcular el desplazamiento.
}