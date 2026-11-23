import java.util.ArrayList;

public class Autobus {

    public static final String[] TERMINALES = {
        "Navojoa", "Obregón", "Empalme", "Guaymas", "Hermosillo",
        "Santa Ana", "Magdalena", "Imuris", "Nogales"
    };
    public static final int TOTAL_ASIENTOS = 20;

    private int terminalActual = 0;                          // índice en TERMINALES
    private Pasajero[] asientos = new Pasajero[TOTAL_ASIENTOS + 1]; // se usan posiciones 1..20
    private ArrayList<Pasajero> historial = new ArrayList<>();     // todos los boletos vendidos
    private double totalGanancia = 0;

    public int getTerminalActual() { return terminalActual; }

    public String getNombreTerminalActual() { return TERMINALES[terminalActual]; }

    public boolean esUltimaTerminal() { return terminalActual == TERMINALES.length - 1; }

    public boolean asientoDisponible(int numero) { return asientos[numero] == null; }

    public int contarDisponibles() {
        int c = 0;
        for (int i = 1; i <= TOTAL_ASIENTOS; i++) {
            if (asientos[i] == null) c++;
        }
        return c;
    }

    /** Vende un boleto. destinoIdx es el índice del destino en TERMINALES. */
    public void venderBoleto(String nombre, int destinoIdx, double precio, int asiento) {
        if (!asientoDisponible(asiento)) {
            throw new IllegalStateException("El asiento " + asiento + " ya está ocupado.");
        }
        if (destinoIdx <= terminalActual) {
            throw new IllegalArgumentException("El destino debe estar adelante de la terminal actual.");
        }
        Pasajero p = new Pasajero(nombre, TERMINALES[terminalActual], TERMINALES[destinoIdx], precio, asiento);
        asientos[asiento] = p;
        historial.add(p);
        totalGanancia += precio;
    }

    /** Avanza a la siguiente terminal, libera asientos y regresa cuántos pasajeros se bajan. */
    public int avanzar() {
        if (esUltimaTerminal()) return 0;
        terminalActual++;
        int bajan = 0;
        for (int i = 1; i <= TOTAL_ASIENTOS; i++) {
            if (asientos[i] != null && asientos[i].getDestino().equals(TERMINALES[terminalActual])) {
                asientos[i] = null;   // el asiento queda disponible
                bajan++;
            }
        }
        return bajan;
    }

    public ArrayList<Pasajero> getHistorial() { return historial; }

    public double getTotalGanancia() { return totalGanancia; }
}