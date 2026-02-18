package entities;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoTest {
    @Nested
    class instanciasAlunoTest{
        @Test
        public void instanciaCompleta(){
            Aluno aluno1 = new Aluno("Alan", "1233323","ads");

            assertNotNull(aluno1);
        }
        @Test
        public void instanciaNomeVazio(){
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Aluno(null, "53535533", "ADS")
            );
        }
        @Test
        public void instanciaMatriculaVazia() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Aluno("Marcos", null, "ADS")
            );
        }
    }
    @Nested
    class incersaoDeNotasTest{
        Aluno aluno1 = new Aluno("Marcos", "22334455", "ADS");

        @Test
        public void adicionarNotaValida(){
            assertTrue(aluno1.adicionarNota(6));
        }

        @Test
        public void adicionarNotaNegativa(){
            assertThrows(
                    IllegalArgumentException.class,
                    () -> aluno1.adicionarNota(-1)
            );
        }

        @Test
        public void adicionarNotaMaiorQueDez(){
            assertThrows(
                    IllegalArgumentException.class,
                    () -> aluno1.adicionarNota(11)
            );
        }

        @Test
        public void verificarTamanhoListaNotas(){
            aluno1.adicionarNota(7);
            assertEquals(aluno1.getQuantidadeNotas(), 1);
            aluno1.adicionarNota(8);
            aluno1.adicionarNota(9);
            assertEquals(aluno1.getQuantidadeNotas(), 3);
        }
    }
    @Nested
    class calculoDeNotasTest{

        Aluno aluno1 = new Aluno("Julio", "22334455", "ADS");
        @Test
        public void mediaNotas() {
            aluno1.adicionarNota(5);
            aluno1.adicionarNota(8);
            aluno1.adicionarNota(6);
            aluno1.adicionarNota(10);

            assertEquals(aluno1.calcularMedia(), 7.25);
        }

        @Test
        public void mediaListaVazia(){
            assertEquals(aluno1.calcularMedia(),0.0);
        }
    }
    @Nested
    class classificacaoAlunoTest{
        Aluno aluno1 = new Aluno("Julio", "22334455", "ADS");

        @Test
        public void aprovacaoTest(){
            aluno1.adicionarNota(9);
            aluno1.adicionarNota(8);
            aluno1.adicionarNota(6);
            aluno1.adicionarNota(10);

            assertTrue(aluno1.estaAprovado());
        }
        @Test
        public void repovacaoTest(){
            aluno1.adicionarNota(3);
            aluno1.adicionarNota(4);
            aluno1.adicionarNota(5);
            aluno1.adicionarNota(6);

            assertFalse(aluno1.estaAprovado());
        }
    }
}

