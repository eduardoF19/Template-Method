package padroescomportamentais.templatemethod;

public class FuncionarioEstagiario extends Funcionario {

    @Override
    protected float percentualBonus() {
        return 0.05f;
    }

    @Override
    public String getTipo() {
        return "FuncionarioEstagiario";
    }
}