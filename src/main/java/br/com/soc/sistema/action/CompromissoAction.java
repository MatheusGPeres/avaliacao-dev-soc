package br.com.soc.sistema.action;

import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.business.AgendaBusiness;
import br.com.soc.sistema.business.CompromissoBusiness;
import br.com.soc.sistema.business.FuncionarioBusiness;
import br.com.soc.sistema.infra.Action;
import br.com.soc.sistema.vo.AgendaVo;
import br.com.soc.sistema.vo.CompromissoVo;
import br.com.soc.sistema.vo.FuncionarioVo;

public class CompromissoAction extends Action {
	private List<CompromissoVo> compromissos = new ArrayList<>();
	private CompromissoBusiness business = new CompromissoBusiness();
	private CompromissoVo compromissoVo = new CompromissoVo();
	private String dataInicial;
	private String dataFinal;
	private List<CompromissoVo> relatorio = new ArrayList<>();

	public String todos() {
		compromissos.addAll(business.trazerTodosOsCompromissos());

		return SUCCESS;
	}

	public String novo() {
		if(compromissoVo.getCodigoFuncionario() == null)
			return INPUT;

		if(compromissoVo.getRowid() == null || compromissoVo.getRowid().isEmpty()) {
			business.salvarCompromisso(compromissoVo);
		}else {
			business.atualizarCompromisso(compromissoVo);
		}

		return REDIRECT;
	}

	public String editar() {
		if(compromissoVo.getRowid() == null || compromissoVo.getRowid().isEmpty())
			return REDIRECT;

		compromissoVo = business.buscarCompromissoPor(compromissoVo.getRowid());

		return INPUT;
	}

	public String excluir() {
		if(compromissoVo.getRowid() == null || compromissoVo.getRowid().isEmpty())
			return REDIRECT;

		business.excluirCompromisso(compromissoVo.getRowid());

		return REDIRECT;
	}

	public String relatorio() {
		if(dataInicial == null && dataFinal == null)
			return "relatorio";

		relatorio = business.gerarRelatorio(dataInicial, dataFinal);

		return "relatorio";
	}

	public String getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(String dataInicial) {
		this.dataInicial = dataInicial;
	}

	public String getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(String dataFinal) {
		this.dataFinal = dataFinal;
	}

	public List<CompromissoVo> getRelatorio() {
		return relatorio;
	}

	public void setRelatorio(List<CompromissoVo> relatorio) {
		this.relatorio = relatorio;
	}

	public List<FuncionarioVo> getListaFuncionarios() {
		return new FuncionarioBusiness().trazerTodosOsFuncionarios();
	}

	public List<AgendaVo> getListaAgendas() {
		return new AgendaBusiness().trazerTodasAsAgendas();
	}

	public List<CompromissoVo> getCompromissos() {
		return compromissos;
	}

	public void setCompromissos(List<CompromissoVo> compromissos) {
		this.compromissos = compromissos;
	}

	public CompromissoVo getCompromissoVo() {
		return compromissoVo;
	}

	public void setCompromissoVo(CompromissoVo compromissoVo) {
		this.compromissoVo = compromissoVo;
	}
}