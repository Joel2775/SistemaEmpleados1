import java.util.ArrayList;
public class Menu {
    private ArrayList<Empleado> empleados;
    private String nombre;

    public Menu(String nombre) {
        this.empleados = new ArrayList<>();
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio ni ser null");
        }
        this.nombre = nombre;
    }

    public void agregarEmpleadoMedioTiempo(Empleado e){
        if (e == null){
            throw new NullPointerException("El empleado no debe estar null");
        }
        empleados.add(e);
        System.out.println("Empleado medio tiempo agregado correctamente");
    }

    public void agregarEmpleadoTiempoCompleto(Empleado e){
        if (e == null){
            throw new NullPointerException("El empleado no debe estar null");
        }
        empleados.add(e);
        System.out.println("Empleado tiempo completo agregado correctamente");
    }

    public void mostrarEmpleados() throws ListaVaciaException {
        String info = "";
        System.out.println("=== LISTA DE EMPLEADOS REGISTRADOS ===");
        for (Empleado empleado: empleados){
            info = "Codigo: " + empleado.getCodigo() + ", Nombre: " + empleado.getNombre() + " " + empleado.getApellido() + ", Cargo: " + empleado.getCargo() + ", Sueldo: " + empleado.sueldoTotal();
        }
        if (empleados.isEmpty()){
            throw new ListaVaciaException("La lista esta vacia.");
        }
        System.out.println(info);
    }

    public void mostrarEstadisticas() throws ListaVaciaException {
        double maxSueldo = 0;
        double promedio = 0;

        if (empleados.isEmpty()){
            throw new ListaVaciaException("La lista esta vacia.");
        }

        for (Empleado e : empleados){
            if (e.getSueldoBase() > maxSueldo) {
                System.out.println("El empleado con mayor sueldo es: " + e.getNombre() + " " + e.getApellido());
                promedio += e.getSueldoBase()/empleados.size();
                System.out.println("El promedio salarial entre todos los empleados es: $ " + promedio);
            }
        }
    }

}
