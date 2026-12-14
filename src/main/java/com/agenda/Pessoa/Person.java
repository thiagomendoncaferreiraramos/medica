package com.agenda.Pessoa;

abstract public class Person {
    private CPF cpf;
    private String name;

    public Person(CPF cpf, String name) {
        this.cpf = cpf;
        this.name = name;
    }

    public String getCpf() {
        return cpf.getCpf();
    }

    public String getName() {
        return name;
    }

}
