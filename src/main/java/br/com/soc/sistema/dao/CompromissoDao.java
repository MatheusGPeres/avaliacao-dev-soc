package br.com.soc.sistema.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.com.soc.sistema.vo.CompromissoVo;

public class CompromissoDao extends Dao {

	private static final String SELECT_COMPROMISSO = "SELECT c.rowid id, c.cd_funcionario cd_funcionario, f.nm_funcionario nm_funcionario, "
			+ "c.cd_agenda cd_agenda, a.nm_agenda nm_agenda, c.dt_compromisso dt_compromisso, c.hr_compromisso hr_compromisso "
			+ "FROM compromisso c "
			+ "JOIN funcionario f ON f.rowid = c.cd_funcionario "
			+ "JOIN agenda a ON a.rowid = c.cd_agenda ";

	public void insertCompromisso(CompromissoVo compromissoVo) {
		StringBuilder query = new StringBuilder("INSERT INTO compromisso (cd_funcionario, cd_agenda, dt_compromisso, hr_compromisso) ")
								.append("VALUES (?, ?, ?, ?)");
		try(
			Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString())){

			int i = 1;
			ps.setInt(i++, Integer.parseInt(compromissoVo.getCodigoFuncionario()));
			ps.setInt(i++, Integer.parseInt(compromissoVo.getCodigoAgenda()));
			ps.setDate(i++, Date.valueOf(LocalDate.parse(compromissoVo.getData())));
			ps.setTime(i++, Time.valueOf(LocalTime.parse(compromissoVo.getHorario())));
			ps.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateCompromisso(CompromissoVo compromissoVo) {
		StringBuilder query = new StringBuilder("UPDATE compromisso SET cd_funcionario = ?, cd_agenda = ?, dt_compromisso = ?, hr_compromisso = ? ")
								.append("WHERE rowid = ?");
		try(
			Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString())){

			int i = 1;
			ps.setInt(i++, Integer.parseInt(compromissoVo.getCodigoFuncionario()));
			ps.setInt(i++, Integer.parseInt(compromissoVo.getCodigoAgenda()));
			ps.setDate(i++, Date.valueOf(LocalDate.parse(compromissoVo.getData())));
			ps.setTime(i++, Time.valueOf(LocalTime.parse(compromissoVo.getHorario())));
			ps.setInt(i++, Integer.parseInt(compromissoVo.getRowid()));
			ps.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void deleteCompromisso(Integer codigo) {
		StringBuilder query = new StringBuilder("DELETE FROM compromisso WHERE rowid = ?");
		try(
			Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString())){

			int i = 1;
			ps.setInt(i++, codigo);
			ps.executeUpdate();
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteByFuncionario(Integer codigoFuncionario) {
		StringBuilder query = new StringBuilder("DELETE FROM compromisso WHERE cd_funcionario = ?");
		try(
				Connection con = getConexao();
				PreparedStatement ps = con.prepareStatement(query.toString())){
			
				int i = 1;
				ps.setInt(i,codigoFuncionario);
				ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	public List<CompromissoVo> findAllCompromissos(){
		StringBuilder query = new StringBuilder(SELECT_COMPROMISSO)
								.append("ORDER BY c.dt_compromisso, c.hr_compromisso");
		try(
			Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString());
			ResultSet rs = ps.executeQuery()){

			List<CompromissoVo> compromissos = new ArrayList<>();
			while (rs.next()) {
				compromissos.add(montarCompromisso(rs));
			}
			return compromissos;
		}catch (SQLException e) {
			e.printStackTrace();
		}

		return Collections.emptyList();
	}
	
	public List<CompromissoVo> findByPeriodo(String dataInicial, String dataFinal){
		StringBuilder query = new StringBuilder(SELECT_COMPROMISSO)
								.append("WHERE c.dt_compromisso BETWEEN ? AND ? ORDER BY c.dt_compromisso, c.hr_compromisso");
		
		try(
				Connection con = getConexao();
				PreparedStatement ps = con.prepareStatement(query.toString())){
				
				int i = 1;
				ps.setDate(i++, Date.valueOf(LocalDate.parse(dataInicial)));
				ps.setDate(i++, Date.valueOf(LocalDate.parse(dataFinal)));
				
				try(ResultSet rs = ps.executeQuery()){
					List<CompromissoVo> compromissos = new ArrayList<>();
					while (rs.next()) {
						compromissos.add(montarCompromisso(rs));
					}
					return compromissos;
				}
			}catch (SQLException e) {
				e.printStackTrace();
			}

			return Collections.emptyList();
		}

	public CompromissoVo findByCodigo(Integer codigo){
		StringBuilder query = new StringBuilder(SELECT_COMPROMISSO)
								.append("WHERE c.rowid = ?");

		try(Connection con = getConexao();
			PreparedStatement ps = con.prepareStatement(query.toString())){

			int i = 1;
			ps.setInt(i, codigo);

			try(ResultSet rs = ps.executeQuery()){
				CompromissoVo vo = null;

				while (rs.next()) {
					vo = montarCompromisso(rs);
				}
				return vo;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	private CompromissoVo montarCompromisso(ResultSet rs) throws SQLException {
		CompromissoVo vo = new CompromissoVo();
		vo.setRowid(rs.getString("id"));
		vo.setCodigoFuncionario(rs.getString("cd_funcionario"));
		vo.setNomeFuncionario(rs.getString("nm_funcionario"));
		vo.setCodigoAgenda(rs.getString("cd_agenda"));
		vo.setNomeAgenda(rs.getString("nm_agenda"));
		vo.setData(rs.getDate("dt_compromisso").toLocalDate().toString());
		vo.setHorario(rs.getTime("hr_compromisso").toLocalTime().toString());
		return vo;
	}
	
	public int countByAgenda(Integer codigoAgenda) {
		StringBuilder query = new StringBuilder("SELECT COUNT(*) total FROM compromisso WHERE cd_agenda = ?");
		
		try(
				Connection con = getConexao();
				PreparedStatement ps = con.prepareStatement(query.toString())){
			
				int i = 1;
				ps.setInt(i, codigoAgenda);
				
				try(ResultSet rs = ps.executeQuery()){
					rs.next();
					return rs.getInt("total");
				}	
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}	
}