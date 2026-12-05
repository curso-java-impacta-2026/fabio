package br.com.impacta.prateleiradigital.web;

import java.io.IOException;
import java.sql.SQLException;

import br.com.impacta.prateleiradigital.controle.FilmeController;
import br.com.impacta.prateleiradigital.negocio.Filme;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FilmeServlet
 */
@WebServlet("/filmes")
public class FilmeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final FilmeController controller = new FilmeController();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			request.setAttribute("filmes", controller.listaDeFilmes());

			request.getRequestDispatcher("/WEB-INF/views/filmes.jsp").forward(request, response);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		try {
			String url = request.getParameter("url");
			Filme filme = new Filme(request.getParameter("titulo"), request.getParameter("diretores"),
					Double.parseDouble(request.getParameter("nota")), Integer.parseInt(request.getParameter("duracao")),
					Integer.parseInt(request.getParameter("ano")), request.getParameter("generos"),
					Integer.parseInt(request.getParameter("numVotos")), url == null ? "" : url);

			if (controller.cadastroDeFilme(filme) == 1) {
				response.sendRedirect(request.getContextPath() + "/filmes");

			} else {
				response.sendError(500, "Não foi possível cadastrar o filme!");
			}

		} catch (NumberFormatException e) {
			response.sendError(400, "Confira os campos numéricos!");
		} catch (SQLException e) {
			throw new ServletException("Erro ao cadastrar o filme!", e);

		}

	}

}
