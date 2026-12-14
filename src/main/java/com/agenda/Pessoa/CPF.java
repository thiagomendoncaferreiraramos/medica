package com.agenda.Pessoa;

public class CPF {
    private String cpf;

    public void setCPF() {
        String canditeCpf;
        do{
            System.out.println("Digite o CPF:");
            canditeCpf = System.console().readLine();
        } while(!isValidCPF(canditeCpf));
        this.cpf = canditeCpf;
    }

    public String getCpf() {
        return cpf;
    }

    private boolean isValidCPF(String candidateCpf) {
        if (candidateCpf == null || candidateCpf.length() != 11) {
            System.out.println("CPF inválido. O CPF deve conter 11 dígitos.");
            return false;
        }

        if (!candidateCpf.matches("\\d{11}")) {
            System.out.println("CPF inválido. O CPF deve conter apenas dígitos.");
            return false;
        }

        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = Character.getNumericValue(candidateCpf.charAt(i));
        }

        int digito10 =  0, digito11 = 0;
        for(int i  = 0; i < 9; i++) {
            digito10 += digits[i] * (10 - i);
        }
        digito10 = 11 - (digito10 % 11);
        if (digito10 > 9) {
            digito10 = 0;
        }

        for(int i  = 0; i < 10; i++) {
            digito11 += digits[i] * (11 - i);
        }
        digito11 = 11 - (digito11 % 11);
        if (digito11 > 9) {
            digito11 = 0;
        }

        if (digits[9] != digito10 || digits[10] != digito11) {
            System.out.println("CPF inválido. O CPF é inválido.");
            return false;
        }

        return true; // Retornar true se o CPF for válido, caso contrário, false
    }
}
