public class funcionario {
    public String nome;
    public double salarioMensal;
    
    public double SalarioAnual() {
        return salarioMensal * 12;
    }

    public void AumentarSalario (double percentual) {
          salarioMensal = salarioMensal + (salarioMensal * (percentual / 100)); 
    }

}