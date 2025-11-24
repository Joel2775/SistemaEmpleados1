import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            Menu menu = new Menu("TechESFOT");

            while (true){
                System.out.println("1. Registrar empleado tiempo completo");
                System.out.println("2. Registrar empleado medio tiempo");
                System.out.println("3. Mostrar empleados registrados");
                System.out.println("4. Mostrar Estadísticas.");
                System.out.println("5. Salir");
                System.out.println("Ingrese una opcion del 1 al 5: ");
                int opcion = scanner.nextInt();
                switch (opcion) {
                    case 1:
                        System.out.println("\n=== Registro del EMpleado de tiempo Completo ===");
                        System.out.println("Ingrese el codigo del Empleado:");
                        int codigo = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Ingrese el nombre del Empleado:");
                        String nombre = scanner.nextLine();
                        System.out.println("Ingrese el apellido del Empleado:");
                        String apellido = scanner.nextLine();
                        System.out.println("Ingrese el cargo del Empleado:");
                        String cargo = scanner.nextLine();
                        System.out.println("Ingrese el sueldo del Empleado:");
                        double sueldoBase = scanner.nextDouble();
                        System.out.println("Ingrese el bono del Empleado:");
                        double bono = scanner.nextDouble();
                        Empleado e1 = new EmpleadosTiempoCompleto(codigo, nombre, apellido, cargo, sueldoBase, bono);
                        menu.agregarEmpleadoTiempoCompleto(e1);
                        break;
                    case 2:
                        System.out.println("\n=== Registro del EMpleado de tiempo Completo ===");
                        System.out.println("Ingrese el codigo del Empleado:");
                        int codigo2 = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Ingrese el nombre del Empleado:");
                        String nombre2 = scanner.nextLine();
                        System.out.println("Ingrese el apellido del Empleado:");
                        String apellido2 = scanner.nextLine();
                        System.out.println("Ingrese el cargo del Empleado:");
                        String cargo2 = scanner.nextLine();
                        double sueldoBase2 = 0;
                        System.out.println("Ingrese las horas trabajadas:");
                        int horas = scanner.nextInt();
                        System.out.println("Ingrese el pago por hora:");
                        double pagoHoras = scanner.nextDouble();
                        Empleado e2 = new EmpleadosMedioTiempo(codigo2, nombre2, apellido2, cargo2, sueldoBase2, horas, pagoHoras);
                        menu.agregarEmpleadoTiempoCompleto(e2);
                        break;
                    case 3:
                        menu.mostrarEmpleados();
                        break;
                    case 4:
                        menu.mostrarEstadisticas();
                        break;
                    case 5:
                        System.out.println("Finalizando...");
                        System.out.println("Gracias por usar nuestro sistema de registro de Empleados ");
                        return;
                    default:
                        System.out.println("Opcion invalida ");
                }
            }
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ListaVaciaException e){
            System.out.println("Error: " + e.getMessage());
        }

    }
}