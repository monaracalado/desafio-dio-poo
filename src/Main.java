import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {
        Curso curso1 = new Curso();
        Curso curso2 = new Curso();

        Mentoria mentoria1 =new Mentoria();
        Mentoria mentoria2 =new Mentoria();

        curso1.setTitulo("Curso de java");
        curso1.setDescrição("Descrição Curso de java");
        curso1.setCargaHoraria(10);

        curso2.setTitulo("Curso de JS");
        curso2.setDescrição("Descrição Curso de JS");
        curso2.setCargaHoraria(5);

        mentoria1.setTitulo("Metoria de Java");
        mentoria1.setDescrição("Descrição Metoria de Java");
        mentoria1.setData(LocalDate.now());

        mentoria2.setTitulo("Metoria de JS");
        mentoria2.setDescrição("Descrição Metoria de JS");
        mentoria2.setData(LocalDate.now());

        System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria1);
        System.out.println(mentoria2);
    }
}
