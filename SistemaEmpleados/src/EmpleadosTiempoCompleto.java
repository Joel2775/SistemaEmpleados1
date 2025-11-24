public class EmpleadosTiempoCompleto extends Empleado{
    private double bono;

    public EmpleadosTiempoCompleto(int codigo, String nombre, String apellido, String cargo, double sueldoBase, double bono) {
        super(codigo, nombre, apellido, cargo, sueldoBase);
        this.bono = bono;
    }

    @Override
    public double sueldoTotal() {
        return getSueldoBase() + bono;
    }

}
