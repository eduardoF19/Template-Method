package padroescomportamentais.templatemethod;

public abstract class Funcionario {

    private int id;
    protected String nome;
    private float salario;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public float calcularBonus() {
        return this.salario * percentualBonus();
    }

    protected abstract float percentualBonus();

    public String getTipo() {
        return "Funcionario";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "id=" + this.id +
                ", nome='" + this.nome + '\'' +
                ", bonus=" + this.calcularBonus() +
                '}';
    }
}