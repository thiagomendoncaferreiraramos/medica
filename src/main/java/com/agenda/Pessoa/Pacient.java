package com.agenda.Pessoa;

public class Pacient extends Person {
    public Pacient(CPF cpf, String name) {
        super(cpf, name);
    }

    @Override
    public String toString() {
        return "Pacient{" +
                "cpf='" + super.getCpf() + '\'' +
                ", name='" + super.getName() + '\'' +
                '}';
    }
}


