public class EmpleadosMedioTiempo extends Empleado{
    private int horas;
    private double pagoHoras;

    public EmpleadosMedioTiempo(int codigo, String nombre, String apellido, String cargo, double sueldoBase, int horas, double pagoHoras) {
        super(codigo, nombre, apellido, cargo, sueldoBase);
        if (horas < 0){
            throw new IllegalArgumentException("Las horas trabajadas no deber ser negativo");
        }
        if (pagoHoras < 0){
            throw new IllegalArgumentException("el pago por horas trabajadas no deber ser negativo");
        }
        this.horas = horas;
        this.pagoHoras = pagoHoras;
    }

    @Override
    public double sueldoTotal() {
        double sueldoHoras;
        sueldoHoras = horas * pagoHoras;
        setSueldoBase(sueldoHoras);
        return sueldoHoras;
    }
}
