package br.com.soc.sistema.business;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import br.com.soc.sistema.dao.CompromissoDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.infra.PeriodoDisponivel;
import br.com.soc.sistema.vo.AgendaVo;
import br.com.soc.sistema.vo.CompromissoVo;

public class CompromissoBusiness {
	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";
	private CompromissoDao dao;

	public CompromissoBusiness() {
		this.dao = new CompromissoDao();
	}

	public List<CompromissoVo> trazerTodosOsCompromissos(){
		return dao.findAllCompromissos();
	}

	public void salvarCompromisso(CompromissoVo compromissoVo) {
		validarCompromisso(compromissoVo);
		try {
			dao.insertCompromisso(compromissoVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do registro");
		}
	}

	public void atualizarCompromisso(CompromissoVo compromissoVo) {
		validarCompromisso(compromissoVo);
		try {
			dao.updateCompromisso(compromissoVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a alteracao do registro");
		}
	}

	public void excluirCompromisso(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			dao.deleteCompromisso(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}

	public CompromissoVo buscarCompromissoPor(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			return dao.findByCodigo(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}
	
	public List<CompromissoVo> gerarRelatorio(String dataInicial, String dataFinal) {
		if(estaVazio(dataInicial) || estaVazio(dataFinal))
			throw new BusinessException("Data inicial e data final sao obrigatorias");

		LocalDate inicial;
		LocalDate fim;
		try {
			inicial = LocalDate.parse(dataInicial);
			fim = LocalDate.parse(dataFinal);
		} catch (DateTimeParseException e) {
			throw new BusinessException("Data inicial ou final invalida");
		}

		if(inicial.isAfter(fim))
			throw new BusinessException("Data inicial nao pode ser maior que a data final");

		return dao.findByPeriodo(dataInicial, dataFinal);
	}

	private void validarCompromisso(CompromissoVo compromissoVo) {
		if(estaVazio(compromissoVo.getCodigoFuncionario()))
			throw new BusinessException("Funcionario nao pode ser em branco");

		if(estaVazio(compromissoVo.getCodigoAgenda()))
			throw new BusinessException("Agenda nao pode ser em branco");

		if(estaVazio(compromissoVo.getData()))
			throw new BusinessException("Data nao pode ser em branco");

		if(estaVazio(compromissoVo.getHorario()))
			throw new BusinessException("Horario nao pode ser em branco");

		if(new FuncionarioBusiness().buscarFuncionarioPor(compromissoVo.getCodigoFuncionario()) == null)
			throw new BusinessException("Funcionario informado nao existe");

		AgendaVo agenda = new AgendaBusiness().buscarAgendaPor(compromissoVo.getCodigoAgenda());
		if(agenda == null)
			throw new BusinessException("Agenda informada nao existe");

		try {
			LocalDate.parse(compromissoVo.getData());
			LocalTime.parse(compromissoVo.getHorario());
		} catch (DateTimeParseException e) {
			throw new BusinessException("Data ou horario invalido");
		}
		
		PeriodoDisponivel periodo = PeriodoDisponivel.buscarPor(agenda.getPeriodoDisponivel());
		if(!periodo.permiteHorario(LocalTime.parse(compromissoVo.getHorario())))
			throw new BusinessException("Horario fora do periodo disponivel da agenda (" + periodo.getDescricao() + ")");
	}

	private boolean estaVazio(String valor) {
		return valor == null || valor.trim().isEmpty();
	}
}