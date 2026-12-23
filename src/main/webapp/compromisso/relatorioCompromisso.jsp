<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title><s:text name="label.titulo.pagina.relatorio"/></title>
		<link rel='stylesheet' href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
	</head>
	<body class="bg-secondary">
		<div class="container">
			<s:form action="/relatorioCompromissos.action" theme="simple">
				<div class="card mt-5">
					<div class="card-header">
						<h5 class="card-title"><s:text name="label.titulo.pagina.relatorio"/></h5>
					</div>

					<div class="card-body">
						<div class="row">
							<div class="col-md-4">
								<label for="dataInicial" class="form-label"><s:text name="label.data.inicial"/></label>
								<s:textfield type="date" id="dataInicial" name="dataInicial" cssClass="form-control"/>
							</div>

							<div class="col-md-4">
								<label for="dataFinal" class="form-label"><s:text name="label.data.final"/></label>
								<s:textfield type="date" id="dataFinal" name="dataFinal" cssClass="form-control"/>
							</div>
						</div>
					</div>

					<div class="card-footer">
						<button type="submit" class="btn btn-primary">
							<s:text name="label.gerar"/>
						</button>

						<s:url action="todosCompromissos" var="voltar"/>

						<a href="${voltar}" class="btn btn-secondary">
							<s:text name="label.voltar"/>
						</a>
						
						<s:if test="dataInicial != null">
							<s:url action="exportarCompromissos" var="urlExportar">
								<s:param name="dataInicial" value="dataInicial"/>
								<s:param name="dataFinal" value="dataFinal"/>
							</s:url>
						
							<a href="${urlExportar}" class="btn btn-success">
								<s:text name="label.exportar"/>
							</a>
						</s:if>
					</div>
				</div>
			</s:form>

			<s:if test="dataInicial != null">
				<div class="row mt-3">
					<table class="table table-light table-striped align-middle">
						<thead>
							<tr>
								<th><s:text name="label.codigo.funcionario"/></th>
								<th><s:text name="label.nome.funcionario"/></th>
								<th><s:text name="label.codigo.agenda"/></th>
								<th><s:text name="label.nome.agenda"/></th>
								<th><s:text name="label.data"/></th>
								<th><s:text name="label.horario"/></th>
							</tr>
						</thead>

						<tbody>
							<s:iterator value="relatorio">
								<tr>
									<td><s:property value="codigoFuncionario"/></td>
									<td><s:property value="nomeFuncionario"/></td>
									<td><s:property value="codigoAgenda"/></td>
									<td><s:property value="nomeAgenda"/></td>
									<td><s:property value="dataFormatada"/></td>
									<td><s:property value="horario"/></td>
								</tr>
							</s:iterator>

							<s:if test="relatorio.isEmpty()">
								<tr>
									<td colspan="6" class="text-center">
										<s:text name="label.relatorio.vazio"/>
									</td>
								</tr>
							</s:if>
						</tbody>
					</table>
				</div>
			</s:if>
		</div>

		<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
	</body>
</html>