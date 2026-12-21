package br.com.soc.sistema.business;

import java.util.List;

import br.com.soc.sistema.dao.AgendaDao;
import br.com.soc.sistema.dao.CompromissoDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.infra.PeriodoDisponivel;
import br.com.soc.sistema.vo.AgendaVo;

public class AgendaBusiness {
	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";
	private AgendaDao agendaDao;
	private CompromissoDao compromissoDao;
	
	public AgendaBusiness() {
		this.agendaDao = new AgendaDao();
		this.compromissoDao = new CompromissoDao();
	}
	
	public List<AgendaVo> trazerTodasAsAgendas(){
		return agendaDao.findAllAgendas();
	}	
	
	public void salvarAgenda(AgendaVo agendaVo) {
		validarAgenda(agendaVo);
		try {
			agendaDao.insertAgenda(agendaVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do registro");
		}
	}

	public void atualizarAgenda(AgendaVo agendaVo) {
		validarAgenda(agendaVo);
		try {
			agendaDao.updateAgenda(agendaVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a alteracao do registro");
		}
	}
	
	public void excluirAgenda(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			int totalCompromissos = compromissoDao.countByAgenda(cod);
			if(totalCompromissos > 0)
				throw new BusinessException("Nao e possivel excluir a agenda, pois ela possui compromissos cadastrados");
			
			agendaDao.deleteAgenda(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}

	private void validarAgenda(AgendaVo agendaVo) {
		if(agendaVo.getNome() == null || agendaVo.getNome().trim().isEmpty())
			throw new BusinessException("Nome nao pode ser em branco");
		
		if(agendaVo.getPeriodoDisponivel() == null || agendaVo.getPeriodoDisponivel().isEmpty())
			throw new BusinessException("Periodo disponivel nao pode ser em branco");
		
		PeriodoDisponivel.buscarPor(agendaVo.getPeriodoDisponivel());
	}
	
	public AgendaVo buscarAgendaPor(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			return agendaDao.findByCodigo(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}
}
