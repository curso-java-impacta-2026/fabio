<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Filmes | Prateleira Digital</title>

<link rel="stylesheet" href="./css/style.css">

</head>
<body>
	<main>
		<h1>Prateleira Digital</h1>

		<c:if test="${empty filmes}">
			<p>Nenhum filme cadastrado.</p>
		</c:if>

		<c:if test="${not empty filmes}">
			<table border='1'>
				<caption>Filmes cadastrados</caption>
				<thead>
					<tr>
						<th scope="col">ID</th>
						<th scope="col">Título</th>
						<th scope="col">Diretores</th>
						<th scope="col">Nota</th>
						<th scope="col">Ano</th>
						<th scope="col">AÇÕES</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="filme" items="${filmes}">
						<tr>
							<td>${filme.id}</td>
							<td><c:out value="${filme.titulo}" /></td>
							<td><c:out value="${filme.diretores}" /></td>
							<td>${filme.nota}</td>
							<td>${filme.ano}</td>
							<td><c:url var="acaoExcluir" value="/excluir" />
								<form method="post" action="${acaoExcluir}">
									<input type="hidden" name="id" value="${filme.id}">
									<button type="submit">Excluir</button>
								</form></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>
	</main>

	<div>
		<c:url var="acaoCadastro" value="/filmes" />

		<h2>Cadastrar filme</h2>

		<form method="post" action="${acaoCadastro}">
			<p>
				<label>Título <input type="text" name="titulo" required></label>
			</p>
			<p>
				<label>Diretores <input type="text" name="diretores"
					required></label>
			</p>
			<p>
				<label>Nota <input type="number" name="nota" step="0.1"
					min="0" max="10" required></label>
			</p>
			<p>
				<label>Duração em minutos <input type="number"
					name="duracao" min="1" required></label>
			</p>
			<p>
				<label>Ano <input type="number" name="ano" required></label>
			</p>
			<p>
				<label>Gêneros <input type="text" name="generos" required></label>
			</p>
			<p>
				<label>Número de votos <input type="number" name="numVotos"
					min="0" required></label>
			</p>
			<p>
				<label>Link do filme <input type="url" name="url"></label>
			</p>
			<button type="submit">Cadastrar</button>
		</form>
	</div>
</body>
</html>