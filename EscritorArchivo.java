
import java.io.FileWriter;
import java.io.IOException; 
import java.io.PrintWriter;

public class EscritorArchivo {
    
    private PrintWriter pw;

    public EscritorArchivo(String nombreArchivo) {
        try {
            pw = new PrintWriter(new FileWriter(nombreArchivo, false));
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    public void escribirEncabezado(int tp, int nf1, int nc1, int nf2, int nc2) {
        if(pw == null) {
            return;
        }

        int numeroReferencias = (nf1 * nc2 * nc1 * 2) + (nf1 * nc2); // # de referencias, cantidad de accesos a M1 y M2 (*2 ya que se accede 2 veces) y se le suma la cantidad de accesos a M3.
        int bytesT = ((nf1 * nc1 * 4) + (nf2 * nc2 * 4) + (nf1 * nc2 * 4)); // # de paginas: Pesos total de las matrices en bytes.
        int numeroPaginas = (bytesT + tp - 1) / tp; // # de paginas: Se divide el peso total entre el tamanio de paginas, se le suma tp-1 para redondear hacia arriba en caso de que no sea un multiplo exacto.
        
        //Encabezado:
        pw.println("TP=" + tp);
        pw.println("NF1=" + nf1);
        pw.println("NC1=" + nc1);
        pw.println("NF2=" + nf2);
        pw.println("NC2=" + nc2);
        pw.println("NR=" + numeroReferencias);
        pw.println("NP=" + numeroPaginas);
    }

    public void escribirReferencia(String matrizId, int fila, int columna, int pagina, int offset) {

        if(pw != null) {
            pw.println("[" + matrizId + "-" + fila + "-" + columna + "]," + pagina + "," + offset);
        }
    }

    public void cerrarArchivo() {
        if (pw != null) {
            pw.close();
        }
    }
}
