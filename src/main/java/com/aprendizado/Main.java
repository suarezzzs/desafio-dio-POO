package com.aprendizado;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso java");
        curso1.setDescricao("descriçao Curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso javaScript");
        curso2.setDescricao("Curso javaScript");
        curso2.setCargaHoraria(12);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria java");
        mentoria1.setDescricao("Mentoria java");
        mentoria1.setData(LocalDate.now());

//        System.out.println("Curso 1: " + curso1.toString());
//        System.out.println("Curso 2: " + curso2.toString());
//        System.out.println("Mentoria 1: " + mentoria1.toString());

        BootCamp bootcamp1 = new BootCamp();
        bootcamp1.setNome("BootCamp java");
        bootcamp1.setDescricao("BootCamp java");
        bootcamp1.getConteudos().add(curso1);
        bootcamp1.getConteudos().add(curso2);
        bootcamp1.getConteudos().add(mentoria1);

        Dev devCarlos = new Dev();
        devCarlos.setNome("Carlos");
        devCarlos.inscreverBootcamp(bootcamp1);
        System.out.println("Conteúdos Inscritos Carlos: " + devCarlos.getConteudosInscritos() );
        devCarlos.progredir();
        System.out.println("Conteúdos concluidos Carlos: " + devCarlos.getConteudosConcluidos() );
        System.out.println("-------");
        System.out.println("Conteúdos concluidos Carlos: " + devCarlos.getConteudosConcluidos() );
        System.out.println("XP: " + devCarlos.calcularXp() );

        Dev devMagno = new Dev();
        devMagno.setNome("Magno");
        devMagno.inscreverBootcamp(bootcamp1);
        System.out.println("Contéudos incritos Magno: " + devMagno.getConteudosInscritos() );
        devMagno.progredir();
        devMagno.progredir();
        devMagno.progredir();
        System.out.println("Contéudos concluidos Magno: " + devMagno.getConteudosConcluidos() );
        System.out.println("-------");
        System.out.println("Contéudos incritos Magno: " + devMagno.getConteudosInscritos() );
        System.out.println("XP: " + devCarlos.calcularXp() );

    }
}
