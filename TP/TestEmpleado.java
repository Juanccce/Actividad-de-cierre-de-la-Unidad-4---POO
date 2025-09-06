public class TestEmpleado {
    public static void main(String[] args) {
        Empleado e1 = new Empleado(101, "Juan Perez", "Analista", 45000.0);
        Empleado e2 = new Empleado("María Gómez", "Programadora");
        Empleado e3 = new Empleado("Carlos Díaz", "Soporte");

        e1.actualizarSalario(10.0);
        e2.actualizarSalario(5000);
        e3.actualizarSalario(5.5);

        System.out.println(e1.toString());
        System.out.println(e2.toString());
        System.out.println(e3.toString());

        System.out.println("Total empleados: " + Empleado.mostrarTotalEmpleados());
    }
}
