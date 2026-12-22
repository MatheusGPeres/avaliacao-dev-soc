<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF8">
<title><s:text name="label.titulo.pagina.consulta" /></title>
<link rel='stylesheet'
	href='webjars/bootstrap/5.1.3/css/bootstrap.min.css'>
</head>
<body class="bg-secondary">
	<div class="container">
		<div class="mt-5"></div>

		<div class="row">
			<table class="table table-light table-striped align-middle">
				<thead>
					<tr>
						<th><s:text name="label.id" /></th>
						<th><s:text name="label.funcionario" /></th>
						<th><s:text name="label.agenda" /></th>
						<th><s:text name="label.data" /></th>
						<th><s:text name="label.horario" /></th>
						<th class="text-end mt-5"><s:text name="label.acao" /></th>
					</tr>
				</thead>

				<tbody>
					<s:iterator value="compromissos">
						<tr>
							<td><s:property value="rowid" /></td>
							<td><s:property value="codigoFuncionario" /> - <s:property
									value="nomeFuncionario" /></td>
							<td><s:property value="codigoAgenda" /> - <s:property
									value="nomeAgenda" /></td>
							<td><s:property value="dataFormatada" /></td>
							<td><s:property value="horario" /></td>
							<td class="text-end"><s:url action="editarCompromissos"
									var="editar">
									<s:param name="compromissoVo.rowid" value="rowid"></s:param>
								</s:url> <a href="${editar}" class="btn btn-warning text-white"> <s:text
										name="label.editar" />
							</a> <s:url action="excluirCompromissos" var="urlExcluir">
									<s:param name="compromissoVo.rowid" value="rowid"></s:param>
								</s:url> <a href="#" class="btn btn-danger" data-bs-toggle="modal"
								data-bs-target="#confirmarExclusao" data-url="${urlExcluir}">
									<s:text name="label.excluir" />
							</a></td>
						</tr>
					</s:iterator>
				</tbody>

				<tfoot class="table-secondary">
					<tr>
						<td colspan="6"><s:url action="novoCompromissos" var="novo" />

							<a href="${novo}" class="btn btn-success"> <s:text
									name="label.novo" />
						</a> <s:url action="relatorioCompromissos" var="urlRelatorio" /> <a
							href="${urlRelatorio}" class="btn btn-primary"> <s:text
									name="label.relatorio" />
						</a></td>
					</tr>
				</tfoot>
			</table>
		</div>
	</div>

	<div class="modal fade" id="confirmarExclusao"
		data-bs-backdrop="static" data-bs-keyboard="false" tabindex="-1"
		aria-labelledby="staticBackdropLabel" aria-hidden="true">
		<div class="modal-dialog" role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">
						<s:text name="label.modal.titulo" />
					</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>

				<div class="modal-body">
					<span><s:text name="label.modal.corpo" /></span>
				</div>

				<div class="modal-footer">
					<a class="btn btn-secondary" data-bs-dismiss="modal"
						aria-label="Close"> <s:text name="label.nao" />
					</a>

					<s:a id="excluir" class="btn btn-primary" style="width: 75px;">
						<s:text name="label.sim" />
					</s:a>
				</div>
			</div>
		</div>
	</div>

	<script src="webjars/bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
	<script>
			var janela = document.getElementById('confirmarExclusao');
			janela.addEventListener('show.bs.modal', function (evento) {
				var botaoClicado = evento.relatedTarget;
				document.getElementById('excluir').href = botaoClicado.getAttribute('data-url');
			});
		</script>
</body>
</html>