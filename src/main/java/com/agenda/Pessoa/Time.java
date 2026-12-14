package com.agenda.Pessoa;

import java.util.ArrayList;
import java.util.List;


public class Time {
    private static List<List<Consulta>> horarios = null;
    private static int countdownday = 0;
    private static class Owner {
        private static Time time = new Time();
    }


    private Time() {
        if (horarios == null) {
            horarios = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                horarios.add(new ArrayList<>());
                for (int j = 0; j < 5; j++) {
                    horarios.get(i).add(new Consulta(null, null, 14+j));
                }
            }
        }
    
    }

    public static Time getInstance() {
        return Owner.time;
    }

    public void advanceTime() {
        Consulta firstDay = horarios.get(0).get(0);
        horarios.get(0).remove(0);
        countdownday++;
        if (countdownday == 5) {
            countdownday = 0;
            horarios.remove(0);
            horarios.add(new ArrayList<>());
            for (int j = 0; j < 5; j++) {
                horarios.get(6).add(new Consulta(null, null, 14+j));
            }
        }

        consulta(firstDay);
    }

    private void consulta(Consulta consulta) {
        Medical medico = consulta.medical();
        Pacient paciente = consulta.pacient();
        int hora = consulta.horario();

        if(medico != null && paciente != null){
            System.out.println("O paciente " + paciente.getName() + " agendou uma consulta com o médico " + medico.getName() + " às " + hora + ":00.");
        }

    }

    public void listarConsultas() {
        for (int i = 0; i < horarios.size(); i++) {
            System.out.println("Dia " + (i + 1) + ":");
            for (int j = 0; j < horarios.get(i).size(); j++) {
                Consulta consulta = horarios.get(i).get(j);
                if (consulta.medical() != null && consulta.pacient() != null) {
                    System.out.println("Horário: " + consulta.horario() + ":00 - Médico: " + consulta.medical().getName() + " - Paciente: " + consulta.pacient().getName());
                } else if(consulta.medical() != null && consulta.pacient() == null){
                    System.out.println("Horário: " + consulta.horario() + ":00 - Médico: " + consulta.medical().getName() + "   - Disponível");
                }else{
                    System.out.println("Horário: " + consulta.horario() + ":00 - Disponível");
                }
            }
        }
    }

    public void  agendaMedico(Medical medico) {
        int dia, horario;

        boolean ahead = true;

        do{
		    do{
			    System.out.println("Digite o dia da consulta (1 a 7):");
			    dia = Integer.parseInt(System.console().readLine());
			    if(dia < 1 || dia > 7){
				    System.out.println("Dia inválido. Digite um valor entre 1 e 7.");
			    }
		    }while(dia < 1 || dia > 7);
		
		    do{
			    System.out.println("Digite o horário da consulta (14 a 18):");
			    horario = Integer.parseInt(System.console().readLine());
			    if(horario < 14 || horario > 18){
				    System.out.println("Horário inválido. Digite um valor entre 14 e 18.");
			    }
		    }while(horario < 14 || horario > 18);


            List<Consulta> consultasDoDia = horarios.get(dia - 1);
            for (int i = 0; i < consultasDoDia.size(); i++) {
                Consulta consulta = consultasDoDia.get(i);
                if (consulta.horario() == horario) {
                    if (consulta.medical() == null && consulta.pacient() == null) {
                        consultasDoDia.set(i, new Consulta(medico, null, horario));
                        System.out.println("Consulta agendada com sucesso!");
                        ahead = false;
                    } else {
                        System.out.println("Horário já ocupado. Escolha outro horário.");
                    }
                }
            }
        }while(ahead);
    }
    public void agendaPaciente(Pacient paciente) {
        int dia, horario;

        boolean ahead = true;

        do{
            do{
                System.out.println("Digite o dia da consulta (1 a 7):");
                dia = Integer.parseInt(System.console().readLine());
                if(dia < 1 || dia > 7){
                    System.out.println("Dia inválido. Digite um valor entre 1 e 7.");
                }
            }while(dia < 1 || dia > 7);
        
            do{
                System.out.println("Digite o horário da consulta (14 a 18):");
                horario = Integer.parseInt(System.console().readLine());
                if(horario < 14 || horario > 18){
                    System.out.println("Horário inválido. Digite um valor entre 14 e 18.");
                }
            }while(horario < 14 || horario > 18);

            List<Consulta> consultasDoDia = horarios.get(dia - 1);
            for (int i = 0; i < consultasDoDia.size(); i++) {
                Consulta consulta = consultasDoDia.get(i);
                if (consulta.horario() == horario) {
                    if (consulta.medical() != null && consulta.pacient() == null) {
                        consultasDoDia.set(i, new Consulta(consulta.medical(), paciente, horario));
                        System.out.println("Consulta agendada com sucesso!");
                        ahead = false;
                    } else {
                        System.out.println("Horário já ocupado ou médico não disponível. Escolha outro horário.");
                    }
                }
            }
        }while(ahead);
    }
}
