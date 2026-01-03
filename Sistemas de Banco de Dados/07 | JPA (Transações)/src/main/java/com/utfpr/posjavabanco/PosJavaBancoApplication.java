package com.utfpr.posjavabanco;

import com.utfpr.posjavabanco.entity.Departamento;
import com.utfpr.posjavabanco.entity.Funcionario;
import com.utfpr.posjavabanco.service.DepartamentoService;
import com.utfpr.posjavabanco.service.FuncionarioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PosJavaBancoApplication {

	private static final Logger log = LoggerFactory.getLogger(PosJavaBancoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(PosJavaBancoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(DepartamentoService departamentoService, FuncionarioService funcionarioService) {

		return (args) -> {
			log.info("");
			log.info("");
			log.info("============= Listagem de um funcionário pelo seu noem e quantidade de dependentes por palavra-chave =============");
			funcionarioService.buscarPorNomeEQuantidadeDependentes("Rodrigo Faro", 2).ifPresent(f -> log.info(f.getNome()));

			log.info("");
			log.info("");
			log.info("============= Listagem de todos os funcionários de um departamento =============");
			for (Funcionario funcionario : funcionarioService.buscarPorDepartamento(1L))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem do primeiro departamento cadastrado =============");
			log.info(departamentoService.buscarPrimeiroDepartamento().getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem do primeiro funcionário com maior salário =============");
			funcionarioService.buscarMaiorSalario().ifPresent(f -> log.info(f.getNome()));

			log.info("");
			log.info("");
			log.info("============= Listagem dos 3 (três) primeiros funcionários que tem os maiores salários =============");
			for (Funcionario funcionario : funcionarioService.buscarTop3Salarios())
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários que não tem dependentes em ordem crescente de nome =============");
			for (Funcionario funcionario : funcionarioService.buscarSemDependentesOrdenado())
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários que tem salário maior que um determinado valor =============");
			for (Funcionario funcionario : funcionarioService.buscarSalarioMaiorQue(2000))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários que tem salário maior que um determinado valor native query =============");
			for (Funcionario funcionario : funcionarioService.buscarSalarioMaiorQueNativo(2000))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários que tem salário maior que um determinado valor native query =============");
			for (Funcionario funcionario : funcionarioService.buscarPorDependentes(2))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários com uma determinada quantidade de dependentes =============");
			for (Funcionario funcionario : funcionarioService.buscarPorDependentes(2))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários que contenham em qualquer parte do seu nome um determinado nome =============");
			for (Funcionario funcionario : funcionarioService.buscarPorParteDoNome("Hebe"))
				log.info(funcionario.getNome());


			log.info("");
			log.info("");
			log.info("============= Listagem de TODOS os Funcionários =============");
			for (Funcionario funcionario : funcionarioService.buscarFuncionarios())
				log.info(funcionario.toString());

			log.info("");
			log.info("");
			log.info("============= Chamada da Procedure =============");
			funcionarioService.aumentarSalarioEmXPorcento(100);

			log.info("");
			log.info("");
			log.info("============= Listagem de TODOS os Funcionários APÓS PROCEDURE =============");
			for (Funcionario funcionario : funcionarioService.buscarFuncionarios())
				log.info(funcionario.toString());

			log.info("");
			log.info("");
			log.info("============= Listagem dos funcionários sem dependentes por departamento com parâmetros nomeados =============");
			for (Funcionario funcionario : funcionarioService.buscarFuncionariosSemDependentesPorDepartamento(1L))
				log.info(funcionario.getNome());

			log.info("");
			log.info("");
			log.info("============= Executar update do departamento dos funcionários de 1 para o 2 =============");
			funcionarioService.alterarDepartamentoParaOutro(1L, 2L);

			log.info("");
			log.info("");
			log.info("============= Executar delete que exclui todos os funcionários de um determinado departamento =============");
			funcionarioService.excluirFuncionariosPorDepartamento(3L);

			log.info("");
			log.info("");
			log.info("============= Executar método para salvar um departamento, associar esse departamento a um funcionário e salvar esse funcionário em um mesmo controle de transação com @Transactional =============");
			Departamento departamento = new Departamento();
			departamento.setNome("Recepção");
			departamentoService.salvarDepartamento(departamento);
		};
	}

}
