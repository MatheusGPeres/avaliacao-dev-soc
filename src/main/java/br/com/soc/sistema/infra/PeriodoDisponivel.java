package br.com.soc.sistema.infra;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import br.com.soc.sistema.exception.BusinessException;

public enum PeriodoDisponivel {
	MANHA("1", "Manhã"),
	TARDE("2", "Tarde"),
	AMBOS("3", "Ambos");
	
	private static final LocalTime FIM_DA_TARDE = LocalTime.of(18, 0);
	
	private String codigo;
	private String descricao;
	private final static Map<String, PeriodoDisponivel> periodos = new HashMap<>();
	
	static {
		Arrays.asList(PeriodoDisponivel.values())
		.forEach(
			periodo -> periodos.put(periodo.getCodigo(), periodo)
		);
	}
	
	private PeriodoDisponivel(String codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}
	
	public static PeriodoDisponivel buscarPor(String codigo) throws IllegalArgumentException {
		if(codigo == null)
			throw new IllegalArgumentException("Informe um codigo valido");
		
		PeriodoDisponivel periodo = getPeriodo(codigo)
				.orElseThrow(() -> new BusinessException("Periodo disponivel informado nao existe"));
		
		return periodo;
	}
	
	private static Optional<PeriodoDisponivel> getPeriodo(String codigo){
		return Optional.ofNullable(periodos.get(codigo));
	}
	
	public String getCodigo() {
		return codigo;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
	public boolean permiteHorario(LocalTime horario) {
		if(!horario.isBefore(FIM_DA_TARDE))
			return false;

		boolean horarioDaManha = horario.isBefore(LocalTime.NOON);

		if(this == MANHA)
			return horarioDaManha;

		if(this == TARDE)
			return !horarioDaManha;

		return true;
	}
}