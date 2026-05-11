package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveRetornarBonusGerente() {
        FuncionarioGerente funcionario = new FuncionarioGerente();
        funcionario.setNome("Carlos");
        funcionario.setSalario(5000.0f);

        assertEquals(1000.0f, funcionario.calcularBonus());
    }

    @Test
    void deveRetornarBonusEstagiario() {
        FuncionarioEstagiario funcionario = new FuncionarioEstagiario();
        funcionario.setNome("Ana");
        funcionario.setSalario(2000.0f);

        assertEquals(100.0f, funcionario.calcularBonus());
    }

    @Test
    void deveRetornarInfoGerente() {
        FuncionarioGerente funcionario = new FuncionarioGerente();
        funcionario.setId(1);
        funcionario.setNome("Carlos");
        funcionario.setSalario(5000.0f);

        assertEquals(
                "FuncionarioGerente{id=1, nome='Carlos', bonus=1000.0}",
                funcionario.getInfo()
        );
    }

    @Test
    void deveRetornarInfoEstagiario() {
        FuncionarioEstagiario funcionario = new FuncionarioEstagiario();
        funcionario.setId(2);
        funcionario.setNome("Ana");
        funcionario.setSalario(2000.0f);

        assertEquals(
                "FuncionarioEstagiario{id=2, nome='Ana', bonus=100.0}",
                funcionario.getInfo()
        );
    }
}