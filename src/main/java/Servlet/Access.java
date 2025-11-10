package Servlet;


import java.io.IOException;
import java.util.Random;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Access")
public class Access extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		//↓URLの取得
		String url = request.getParameter("url");
		session.setAttribute("url", url);
		//ここにAIで判別した結果の値を取得する。またURLの取得方法も調べる。
		Random ran = new Random();
		int n = 5;//ran.nextInt(7);
		System.out.println(n);
		if(n == 6) {
			//値を受け取れなかった時
			System.out.println("値を受け取れませんでした。");
			
		} else if(n >= 3.5) {
			//偽サイトの可能性がある場合
			System.out.println("これは偽サイトの可能性があります。");
			RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/WEB-INF/jsp/alert.jsp");
			dispatcher.forward(request, response);
		} else {
			//正規のサイトの場合
			System.out.println("これは正規のサイトです。");
			response.sendRedirect("URL");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
