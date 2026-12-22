package br.com.soc.sistema.business;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.soc.sistema.dao.FuncionarioDao;
import br.com.soc.sistema.dao.CompromissoDao;
import br.com.soc.sistema.exception.BusinessException;
import br.com.soc.sistema.filter.FuncionarioFilter;
import br.com.soc.sistema.vo.FuncionarioVo;

public class FuncionarioBusiness {

	private static final String FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO = "Foi informado um caracter no lugar de um numero";
	private FuncionarioDao funcionarioDao;
	private CompromissoDao compromissoDao;
	
	public FuncionarioBusiness() {
		this.funcionarioDao = new FuncionarioDao();
		this.compromissoDao = new CompromissoDao();
	}
	
	public List<FuncionarioVo> trazerTodosOsFuncionarios(){
		return funcionarioDao.findAllFuncionarios();
	}	
	
	public void salvarFuncionario(FuncionarioVo funcionarioVo) {
		validarNome(funcionarioVo);
		try {
			funcionarioDao.insertFuncionario(funcionarioVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a inclusao do registro");
		}
	}

	public void atualizarFuncionario(FuncionarioVo funcionarioVo) {
		validarNome(funcionarioVo);
		try {
			funcionarioDao.updateFuncionario(funcionarioVo);
		} catch (Exception e) {
			throw new BusinessException("Nao foi possivel realizar a alteracao do registro");
		}
	}
	
	public void excluirFuncionario(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			compromissoDao.deleteByFuncionario(cod);
			funcionarioDao.deleteFuncionario(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}

	private void validarNome(FuncionarioVo funcionarioVo) {
		if(funcionarioVo.getNome() == null || funcionarioVo.getNome().trim().isEmpty())
			throw new BusinessException("Nome nao pode ser em branco");
	}
	
	public List<FuncionarioVo> filtrarFuncionarios(FuncionarioFilter filter){
		List<FuncionarioVo> funcionarios = new ArrayList<>();
		
		switch (filter.getOpcoesCombo()) {
			case ID:
				try {
					Integer codigo = Integer.parseInt(filter.getValorBusca());
					funcionarios.add(funcionarioDao.findByCodigo(codigo));
				}catch (NumberFormatException e) {
					throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
				}
			break;

			case NOME:
				funcionarios.addAll(funcionarioDao.findAllByNome(filter.getValorBusca()));
			break;
		}
		
		return funcionarios;
	}
	
	public FuncionarioVo buscarFuncionarioPor(String codigo) {
		try {
			Integer cod = Integer.parseInt(codigo);
			return funcionarioDao.findByCodigo(cod);
		}catch (NumberFormatException e) {
			throw new BusinessException(FOI_INFORMADO_CARACTER_NO_LUGAR_DE_UM_NUMERO);
		}
	}
}
