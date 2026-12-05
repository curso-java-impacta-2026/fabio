package br.com.impacta.prateleiradigital.web;

import java.io.IOException;

import br.com.impacta.prateleiradigital.controle.FilmeController;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ServletExcluir
 */
@WebServlet("/excluir")
public class ServletExcluir extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final FilmeController controller = new FilmeController();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// ID do filme para exclusão:
		int id = Integer.parseInt(request.getParameter("id"));

		try {

			if (controller.excluirFilme(id) == 1) {
				response.sendRedirect(request.getContextPath() + "/filmes");
			} else {
				response.sendError(500, "Não foi possível excluir o filme!");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
