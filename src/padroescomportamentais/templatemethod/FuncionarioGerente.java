package padroescomportamentais.templatemethod;

public class FuncionarioGerente extends Funcionario {

    @Override
    protected float percentualBonus() {
        return 0.20f;
    }

    @Override
    public String getTipo() {
        return "FuncionarioGerente";
    }
}