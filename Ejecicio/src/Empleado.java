import java.util.*;

public class Empleado {

    double CalcularSalario(){
        return 0;
    }
}
class EmpleadoHoras extends Empleado{

    private String  Emp_Horas ;
    private double Documento ;
    private double Salario;
    private float HoraTrabajadas;
    private double TarifaHora = 25000;

    public String getEmp_Horas() {
        return Emp_Horas;
    }

    public void setEmp_Horas(String emp_Horas) {
        Emp_Horas = emp_Horas;
    }

    public double getDocumento() {
        return Documento;
    }

    public void setDocumento(double documento) {
        Documento = documento;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

    public float getHoraTrabajadas() {
        return HoraTrabajadas;
    }

    public void setHoraTrabajadas(float horaTrabajadas) {
        HoraTrabajadas = horaTrabajadas;
    }

    public double getTarifaHora() {
        return TarifaHora;
    }

    public void setTarifaHora(double tarifaHora) {
        TarifaHora = tarifaHora;
    }

    public EmpleadoHoras(){
        Salario = Salario;
    }
    @Override
    public double CalcularSalario() {
        return Salario = TarifaHora*HoraTrabajadas;
    }

    public void DatosHoras(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese los siguientes campos solicitados: ");
        System.out.println(" ----------------------------------------------------- ");
        System.out.println("Nombre del empleado: ");
        Emp_Horas = sc.nextLine();
        System.out.println("Ingrese el Sueldo del empleado : " );
        HoraTrabajadas = sc.nextInt();
        System.out.println("Ingrese el documento de empleado # : ");
        Documento = sc.nextDouble();
        }

    public void ImprimirHoras(){

        System.out.println("Estos son los sueldos por hora de cada empleado y su documento :");
        System.out.println("-------------------------------");
        System.out.println("El empleado : " +  Emp_Horas + " con documento : " + Documento + "su suelado es de :" + CalcularSalario());

    }
    }



class Empleadofijo extends Empleado {

    private String[] Emp_Fijo = {"Nicolas", "Duvan", "Sebastian"};
    private double Documento;
    private double Salario;

    public String[] getEmp_Fijo() {
        return Emp_Fijo;
    }

    public void setEmp_Fijo(String[] emp_Fijo) {
        Emp_Fijo = emp_Fijo;
    }

    public double getDocumento() {
        return Documento;
    }

    public void setDocumento(double documento) {
        Documento = documento;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

    public Empleadofijo() {
        this.Salario = Salario;
    }

    @Override
    public double CalcularSalario() {
        return Salario = Salario + this.Documento;
    }

    public void DatosFijo() {
        Scanner sc = new Scanner(System.in);
        String Emp_Fijo;

        System.out.println("Ingrese los siguientes campos solicitados: ");
        System.out.println(" ----------------------------------------------------- ");
        System.out.println("Nombre del empleado: ");
        Emp_Fijo = sc.nextLine();
        System.out.println("Ingrese los las horas trabajadas del empleado # : " );
        Salario = sc.nextInt();
        System.out.println("Ingrese el documento de empleado # : ");
        Documento = sc.nextDouble();
    }
    public void ImprimirFijo() {

        System.out.println("Estos son los sueldos por hora de cada empleado y su documento :");

        System.out.println(" EL empleado  "  + " " + Emp_Fijo + "Con documento " +Documento + " su sueldo es : " + CalcularSalario());

    }
}