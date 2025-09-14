

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DataErrorServlet
 */
//@WebServlet("/DataErrorServlet")
public class DataErrorServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html;charset=euc-kr");
		
		PrintWriter out = response.getWriter();
		
		out.println("<html>");
		out.println("<head><title>덧셈 프로그램 - 에러 화면</title></head>");
		out.println("<body>");
		
		out.println("잘못된 데이터가 입력되었습니다.");
		out.println("</body>");
		out.println("</html>");
		
		return;		
	}
}