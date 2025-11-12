public class Emp {
    private String nombre;
    private double salario;
    private String departamento;

    public Emp() {
    }

    public double getSalario() {
        return salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSalario(double salario) {
        if (salario < 0){
            System.out.println("El salario no puede ser menor que 0.");
        } else{
            this.salario = salario;
        }
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void mostrarInfo(){
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Salario: " + getSalario());
        System.out.println("Nombre: " + getNombre());


    }
}
