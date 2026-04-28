import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContaBancariaTest {

    @Test
    void saldodoInicial() {
        ContaBancaria conta = new ContaBancaria(100);
        assertEquals(100, conta.getSaldo());
    }

    @Test
    void depositar() {
        ContaBancaria conta = new ContaBancaria(100);
        conta.depositar(50);
        assertEquals(150, conta.getSaldo());
    }

    @Test
    void sacar() {
        ContaBancaria conta = new ContaBancaria(100);
        conta.sacar(40);
        assertEquals(60, conta.getSaldo());
    }

    @Test
    void naoDevePermitirSaqueMaiorQueSaldo() {
        ContaBancaria conta = new ContaBancaria(100);
        assertThrows(IllegalArgumentException.class, () -> conta.sacar(200));
    }
}

//O TDD ajuda a organizar o desenvolvimento, começando pelos testes antes do código.
//Isso garante que o sistema faça exatamente o que foi planejado.
//Além disso, os testes evitam erros e deixam o código mais seguro e fácil de manter.