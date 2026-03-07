
public class Main{
    public static void main(String[] args) {

        if(args.length != 6) {
            System.out.println("Uso apropiado: <TP> <NF1> <NC1> <NF2> <NC2> <NombreArchivo>");
            System.out.println("Ejemplo: java Main 4096 6 6 6 8 referencias.txt");
            return;
        }
        try {
            int tp = Integer.parseInt(args[0]);
            int nf1 = Integer.parseInt(args[1]);
            int nc1 = Integer.parseInt(args[2]);
            int nf2 = Integer.parseInt(args[3]);
            int nc2 = Integer.parseInt(args[4]);
            String nombreArchivo = args[5];

        if(nc1 != nf2) {
            System.out.println("Error: El número de columnas de la primera matriz debe ser igual al número de filas de la segunda matriz.");
            return;
        }
        System.out.println("Configuracion guardada, generando archivo..." + nombreArchivo);

        EscritorArchivo pw = new EscritorArchivo(nombreArchivo);
        pw.escribirEncabezado(tp, nf1, nc1, nf2, nc2);

        SimuladorMemoria simulador =  new SimuladorMemoria(tp, nf1, nc1, nf2, nc2);
        simulador.calcularMultiplicacion(pw);
        pw.cerrarArchivo();
        
        System.out.println("Archivo generado de forma exitosa");


        } catch (NumberFormatException e) {
            System.out.println("Error: Todos los argumentos numéricos deben ser enteros.");
        }
    }
    }
