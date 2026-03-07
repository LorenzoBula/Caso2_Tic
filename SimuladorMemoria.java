public class SimuladorMemoria {
    // Debo entender muy bien como traducir las coordenadas de un espacio bidimensional, como lo es 
    // la memoria, a un espacio unidimensional, como lo es un arreglo.

    //Orden almacenado de las matrices: Matriz1, Matriz2, Matriz3
    //Cada numero entero dentro de una matriz ocupa 4 bytes de memoria.
    // Posicion de un numero entero de la matriz en un arreglo unidimensional: (fila * numeroColumnas + columna) * 4
    // No todas las matrices empiezan en el byte 0, por lo que se debe considerar el desplazamiento de cada matriz en el arreglo unidimensional.
    //(NF1 * NC1 * 4) es la ecuacion para calcular el desplazamiento.

    private int tp, nf1, nc1, nf2, nc2; // Definicion de variables.

    public SimuladorMemoria(int tp, int nf1, int nc1, int nf2, int nc2) {
        this.tp = tp;
        this.nf1 = nf1;
        this.nc1 = nc1;
        this.nf2 = nf2;
        this.nc2 = nc2;
    } // Constructor de SimuladorMemoria.


    public void calcularMultiplicacion(EscritorArchivo pw) {

        int m1Bytes = nf1 * nc1 * 4; // tamanio total de la matriz 1 en bytes.
        int m2Bytes = nf2 * nc2 * 4; // tamanio total de la matriz 2 en bytes.

        for(int i= 0; i< nf1; i++) { // i sera el ancla de las filas de la matriz 1.
            for(int j = 0; j < nc2; j++) { // j sera el ancla de las columnas de la matriz 2.
                for(int k = 0; k < nc1 ; k++) { // k es el cursos que se mueve sacando numero dependiendo de donde este i y j.
                    
                    int direccionM1 = ((i * nc1) + k) *4; // funciona como lector, la expresion en parentesis calcula la cantidad de casillas que se han leido hasta el momento y se multiplica por 4 bytes.
                    int paginaM1 = direccionM1 / tp; // Se divide la direccion entre el tamanio de paginas para saber la pagina de acceso.
                    int offsetM1 = direccionM1 % tp; // Se obtiene el offset con ayuda de modulo.
                    pw.escribirReferencia("M1", i, k, paginaM1, offsetM1); // Se escribe la referencia de la pagina y el offset.



                    int dreccionM2Relativa = ((k * nc2) + j) *4; // Lo mismo pero en la matriz 2, tmb se multiplica por los 4 bytes.
                    int direccionM2Absoluta = m1Bytes + dreccionM2Relativa; // Se suma el peso de m1Bytes al calculo realizado con anterioridad.
                    int paginaM2 = direccionM2Absoluta / tp; // Se divide la direccion entre el tamanio de paginas para saber la pagina de acceso.
                    int offsetM2 = direccionM2Absoluta % tp; // Se obtiene el offset con ayuda de modulo.
                    pw.escribirReferencia("M2", k, j, paginaM2, offsetM2); // Se escribe la referencia de la pagina y el offset.
                }

                int direccionM3Relativa = ((i * nc2) + j) *4; // funciona como lector, la expresion en parentesis calcula la cantidad de casillas que se han leido hasta el momento y se multiplica por 4 bytes.
                int direccionM3Absoluta = m1Bytes + m2Bytes + direccionM3Relativa; // Ahora se le suma a lo ocupado por M1 y M2 lo de M3.
                int paginaM3 = direccionM3Absoluta / tp; // Se divide la direccion entre el tamanio de paginas para saber la pagina de acceso.
                int offsetM3 = direccionM3Absoluta % tp; // Se obtiene el offset con ayuda de modulo.
                pw.escribirReferencia("M3", i, j, paginaM3, offsetM3); // Se escribe la referencia de la pagina y el offset.
            }
        }
    }
}