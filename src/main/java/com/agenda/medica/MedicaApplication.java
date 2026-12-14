package com.agenda.medica;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.agenda.Pessoa.*;

@SpringBootApplication
public class MedicaApplication {
	private static List<Medical> medicals = new ArrayList<>();
	private static List<Pacient> pacients = new ArrayList<>();

	public static void main(String[] args) {
		/*medicals.add(new Medical("12345678900", "Dr. Godofredo Epaminondas", "CRM12345"));
		medicals.add(new Medical("09876543210", "Dr. James Torrada", "CRM67890"));
		medicals.add(new Medical("11223344556", "Dr. Maria Silva", "CRM54321"));
		pacients.add(new Pacient("12345678900", "John Doe"));
		pacients.add(new Pacient("09876543210", "Jane Smith"));
		pacients.add(new Pacient("11223344556", "Bob Johnson"));
		pacients.add(new Pacient("22334455667", "Alice Brown"));
		pacients.add(new Pacient("33445566778", "Charlie Davis"));
		*/
		System.out.println("Iniciando");
		Time time = Time.getInstance();

		int  option = 0;

		do {
			System.out.println("Escolha uma opção:");
			System.out.println("1 - Agendar consulta");
			System.out.println("2 - Cancelar consulta");
			System.out.println("3 - Listar consultas");
			System.out.println("4 - Sair");
			System.out.println("5 - Cadastrar médico");
			System.out.println("6 - Cadastrar paciente");
			System.out.println("7 - Listar médicos");
			System.out.println("8 - Listar pacientes");
			System.out.println("9 - Continuar");
			System.out.println("10 - Agendar médicos");

			System.out.print("Opção: ");
			option = Integer.parseInt(System.console().readLine());

			switch (option) {
				case 1:
					agendarConsulta();
					break;
				case 2:
					// Cancelar consulta
					break;
				case 3:
					listarConsultas();
					break;
				case 4:
					System.out.println("Saindo...");
					break;
				case 5:
					cadastrarMedico();
					break;
				case 6:
					cadastrarPaciente();
					break;
				case 7:
					listarMedicos();
					break;
				case 8:
					listarPacientes();
					break;
				case 9:
					// Continuar
					break;
				case 10:
					agendarMedicos();
					break;
				default:
					System.out.println("Opção inválida. Tente novamente.");
			}

			if (option <= 10 && option != 4){
				System.out.println("Avançando o tempo...");
				time.advanceTime();
				System.console().readLine();
			}
		} while (option != 4);



		//SpringApplication.run(MedicaApplication.class, args);
	}
	private static void cadastrarMedico() {
		
		CPF cpf = new CPF();
		cpf.setCPF();
		System.out.println("Digite o nome do médico:");
		String nome = System.console().readLine();
		System.out.println("Digite o CRM do médico:");
		String crm = System.console().readLine();

		Medical medico = new Medical(cpf, nome, crm);
		medicals.add(medico);
		System.out.println("Médico cadastrado com sucesso!");
	}

	private  static void listarMedicos(){
		for(Medical medico : medicals){
			System.out.println(medico);
		}
		System.console().readLine();
	}

	private static void listarPacientes(){
		for(Pacient paciente : pacients){
			System.out.println(paciente);
		}
		System.console().readLine();
	}

	private static void cadastrarPaciente() {
		CPF cpf = new CPF();
		cpf.setCPF();
		System.out.println("Digite o nome do paciente:");
		String nome = System.console().readLine();

		Pacient paciente = new Pacient(cpf, nome);
		pacients.add(paciente);
		System.out.println("Paciente cadastrado com sucesso!");
	}

	private static void listarConsultas() {
		Time time = Time.getInstance();
		time.listarConsultas();
	}


	private static Medical isCpfMedical(CPF cpf) {
		for (Medical medico : medicals) {
			if (medico.getCpf().equals(cpf.getCpf())) {
				return medico;
			}
		}
		return null;
	}
	private static void agendarMedicos() {
		CPF cpf = new CPF();
		cpf.setCPF();

		Medical medico = isCpfMedical(cpf);
		if (medico == null) {
			System.out.println("CPF não encontrado na lista de médicos.");
			return;
		}

		listarConsultas();

		
		

		Time time = Time.getInstance();

		time.agendaMedico(medico);

	}

	private  static Pacient isCpfPacient(CPF cpf) {
		for (Pacient paciente : pacients) {
			if (paciente.getCpf().equals(cpf.getCpf())) {
				return paciente;
			}
		}
		return null;
	}

	private static void agendarConsulta() {
		CPF cpf = new CPF();
		cpf.setCPF();

		Pacient paciente = isCpfPacient(cpf);
		if (paciente == null) {
			System.out.println("CPF não encontrado na lista de pacientes.");
			return;
		}

		listarConsultas();

		Time time = Time.getInstance();

		time.agendaPaciente(paciente);
	}
}
