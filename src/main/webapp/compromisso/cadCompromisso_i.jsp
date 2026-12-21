<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF8">
		<title><s:text name="label.titulo.pagina.cadastro"/></title>
		<link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
	</head>
	<body class="bg-secondary">
		<div class="container">
			<s:form action="/novoCompromissos.action">
				<div class="card mt-5">
					<div class="card-header">
						<div class="row">
							<div class="col-sm-5">
								<s:url action="todosCompromissos" var="todos"/>
								<a href="${todos}" class="btn btn-success">Compromissos</a>
							</div>
							<div class="col-sm">
								<h5 class="card-title">Compromisso</h5>
							</div>
						</div>
					</div>

					<div class="card-body">
						<div class="row align-items-center">
							<label for="id" class="col-sm-2 col-form-label text-center">
								Código:
							</label>
							<div class="col-sm-2">
								<s:textfield cssClass="form-control" id="id" name="compromissoVo.rowid" readonly="true"/>
							</div>
						</div>

						<div class="row align-items-center mt-3">
							<label for="funcionario" class="col-sm-2 col-form-label text-center">
								Funcionário:
							</label>
							<div class="col-sm-5">
								<s:select cssClass="form-select" id="funcionario"
									name="compromissoVo.codigoFuncionario"
									list="listaFuncionarios"
									headerKey="" headerValue="Escolha..."
									listKey="rowid" listValue="%{rowid + ' - ' + nome}"/>
							</div>
						</div>

						<div class="row align-items-center mt-3">
							<label for="agenda" class="col-sm-2 col-form-label text-center">
								Agenda:
							</label>
							<div class="col-sm-5">
								<s:select cssClass="form-select" id="agenda"
									name="compromissoVo.codigoAgenda"
									list="listaAgendas"
									headerKey="" headerValue="Escolha..."
									listKey="rowid" listValue="%{rowid + ' - ' + nome + ' (' + descricaoPeriodo + ')'}"/>
							</div>
						</div>

						<div class="row align-items-center mt-3">
							<label for="data" class="col-sm-2 col-form-label text-center">
								Data:
							</label>
							<div class="col-sm-3">
								<s:textfield type="date" cssClass="form-control" id="data" name="compromissoVo.data"/>
							</div>
						</div>

						<div class="row align-items-center mt-3">
							<label for="horario" class="col-sm-2 col-form-label text-center">
								Horário:
							</label>
							<div class="col-sm-2">
								<s:textfield type="time" cssClass="form-control" id="horario" name="compromissoVo.horario"/>
							</div>
						</div>
					</div>

					<div class="card-footer">
						<div class="form-row">
							<button class="btn btn-primary col-sm-4 offset-sm-1">Salvar</button>
							<button type="reset" class="btn btn-secondary col-sm-4 offset-sm-2">Limpar Formulario</button>
						</div>
					</div>
				</div>
			</s:form>
		</div>

		<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
	</body>
</html>