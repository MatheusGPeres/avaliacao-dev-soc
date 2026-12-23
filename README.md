# Desafio técnico – AGE Technology

Aplicação web para cadastro de funcionários, agendas e compromissos, com relatório de compromissos por período em tela e em Excel.

## Tecnologias

Java 8, Struts 2 (2.5.28.3), H2 em memória, Jetty (plugin do Maven), Maven, Bootstrap 5, Apache POI 5.5.1 e Eclipse.

## Como executar

1. Ter o JDK 8 instalado. O Eclipse já traz o Maven embutido.
2. No Eclipse: **File → Import → Maven → Existing Maven Projects** e selecionar a pasta do projeto.
3. Botão direito no projeto → **Run As → Maven build...** → em Goals, `jetty:run`. Pelo terminal: `mvn jetty:run`.
4. Acessar http://localhost:8080/avaliacao/todosFuncionarios.action

O banco H2 é em memória e é recriado a cada inicialização pelo script `CRIA_TABELAS_E_INSERE_REGISTROS_INICIAIS.sql`, que já cadastra alguns funcionários, agendas e compromissos de exemplo.

## Telas

| Tela | Endereço |
| --- | --- |
| Funcionários | /avaliacao/todosFuncionarios.action |
| Agendas | /avaliacao/todosAgendas.action |
| Compromissos | /avaliacao/todosCompromissos.action |
| Relatório | /avaliacao/relatorioCompromissos.action |
| Console do H2 | /avaliacao/h2-console (JDBC URL `jdbc:h2:mem:avaliacao`, usuário e senha em branco) |

## O que foi feito

1. Alterar e excluir funcionários.
2. CRUD de agendas, com o período disponível (Manhã, Tarde ou Ambos) em um select.
3. CRUD de compromissos (funcionário, agenda, data e horário).
4. Ao excluir um funcionário, os compromissos dele também são excluídos.
5. Uma agenda que tem compromissos não pode ser excluída.
6. Um compromisso fora do período disponível da agenda é recusado.
7. Relatório de compromissos por período, em tela e com exportação para Excel (.xlsx).

## Decisões

- **Horários dos períodos:** o PDF não define os horários, então considerei Manhã até 11:59 e Tarde de 12:00 a 17:59. A partir das 18:00 o compromisso é recusado em qualquer agenda, inclusive nas de período Ambos.
- **Códigos:** gerados pelo banco (auto_increment).
- **Relatório:** as duas datas são obrigatórias, a data inicial não pode ser maior que a final, e o período inclui os dois dias informados.
- **Excel:** formato .xlsx com Apache POI, gerado em memória, sem gravar arquivo no servidor.
- **commons-io 2.21.0 no pom.xml:** o Struts trazia a versão 2.6, que não tem classes que o POI 5.5.1 usa. Declarar a versão no pom.xml faz o Maven usar a mais nova.

## Ajustes no código que já existia

- **Acentos:** o `cadFuncionario_i.jsp` e o `cadFuncionario_b.jsp` declaravam `charset=ISO-8859-1`, e salvar um nome com acento dava erro 400 (`NotUtf8Exception`). Troquei para UTF-8 na `<%@ page %>` dos dois arquivos.
- **XSS:** a listagem de funcionários mostrava os dados com `${}`, que coloca o texto na página do jeito que foi digitado. Um nome como `<script>...</script>` seria executado pelo navegador. Troquei por `<s:property>`, que converte os caracteres especiais do HTML (como `<` vira `&lt;`) e faz o texto ser mostrado, não executado.
- **Nome em branco:** criei o método `validarNome` no `FuncionarioBusiness`, chamado antes de salvar e de atualizar. Ele recusa nome vazio ou só com espaços (`trim()`), lançando uma `BusinessException`.

## Limitações e próximos passos

- A exclusão de um funcionário e dos compromissos dele não roda numa única transação: se a segunda parte falhar, a primeira já foi gravada. O certo seria usar `setAutoCommit(false)` com commit e rollback.
- Os erros de regra aparecem na página de erro do Struts (devMode). O ideal seria mostrar a mensagem no próprio formulário.
- O Struts 2.5.28.3 é afetado pela CVE-2024-53677, uma falha crítica no upload de arquivos que permite gravar arquivos fora da pasta esperada e pode levar à execução remota de código. Este projeto não tem upload de arquivos, mas uma boa prática seria atualizar para a versão mais recente.
