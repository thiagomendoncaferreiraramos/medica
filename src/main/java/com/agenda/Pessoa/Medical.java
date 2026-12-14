package com.agenda.Pessoa;

public class Medical extends Person {
    private String crm;
    public Medical(CPF cpf, String name, String candidateCrm) {
        super(cpf, name);
        this.crm = candidateCrm;
    }

    public String getCrm() {
        return crm;
    }

    @Override
    public String toString() {
        
        return "Medical{" +
                "crm='" + crm + '\'' +
                ", cpf='" + super.getCpf() + '\'' +
                ", name='" + super.getName() + '\'' +
                '}';
    }
}
