public class Main {
    public static void main(String[] args){
        Emp empleado = new Emp();

        empleado.setNombre("Lorena García");
        empleado.setDepartamento("Recursos Humanos");
        empleado.setSalario(-45.90);

        System.out.println("INFORMACIÓN EMPLEADO: ");
        empleado.mostrarInfo();

        Emp empleado2 = new Emp();

        empleado2.setNombre("Samuel");
        empleado2.setDepartamento("Ventas");
        empleado2.setSalario(2500.00);

        System.out.println(" ");
        System.out.println("MOSTRAR INFORMACIÓN EMPLEADO2: ");
        empleado2.mostrarInfo();
    }
}
