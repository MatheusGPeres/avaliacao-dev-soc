package br.com.soc.sistema.action;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import br.com.soc.sistema.business.AgendaBusiness;
import br.com.soc.sistema.business.CompromissoBusiness;
import br.com.soc.sistema.business.FuncionarioBusiness;
import br.com.soc.sistema.exception.BusinessException;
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
	private InputStream arquivo;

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
	
	public String exportar() {
		relatorio = business.gerarRelatorio(dataInicial, dataFinal);
		
		try(Workbook planilha = new XSSFWorkbook()){
			Sheet aba = planilha.createSheet("Compromissos");
			
			Row cabecalho = aba.createRow(0);
			cabecalho.createCell(0).setCellValue(getText("label.codigo.funcionario"));
			cabecalho.createCell(1).setCellValue(getText("label.nome.funcionario"));
			cabecalho.createCell(2).setCellValue(getText("label.codigo.agenda"));
			cabecalho.createCell(3).setCellValue(getText("label.nome.agenda"));
			cabecalho.createCell(4).setCellValue(getText("label.data"));
			cabecalho.createCell(5).setCellValue(getText("label.horario"));
			
			int numeroLinha = 1;
			for(CompromissoVo compromisso : relatorio) {
				Row linha = aba.createRow(numeroLinha++);
				linha.createCell(0).setCellValue(compromisso.getCodigoFuncionario());
				linha.createCell(1).setCellValue(compromisso.getNomeFuncionario());
				linha.createCell(2).setCellValue(compromisso.getCodigoAgenda());
				linha.createCell(3).setCellValue(compromisso.getNomeAgenda());
				linha.createCell(4).setCellValue(compromisso.getDataFormatada());
				linha.createCell(5).setCellValue(compromisso.getHorario());
			}
			
			ByteArrayOutputStream saida = new ByteArrayOutputStream();
			planilha.write(saida);
			arquivo = new ByteArrayInputStream(saida.toByteArray());
		}catch(IOException e) {
			throw new BusinessException("Erro ao gerar o arquivo do relatorio");
		}
		
		return "exportar";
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
	
	public InputStream getArquivo() {
		return arquivo;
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