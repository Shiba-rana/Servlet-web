import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

@WebServlet("/login")
public class FirstServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("username");
        String city = req.getParameter("city");

//        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter writer = resp.getWriter();

        writer.println("Hello " + name);
        writer.println("You are from " + city);

        writer.close();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String name = req.getParameter("username");
        String city = req.getParameter("city");


        PrintWriter write = resp.getWriter();



        if(name != null && !name.trim().isEmpty() && city != null && !city.trim().isEmpty()) {
//            write.println("<h1>Hello " + name + "</h1>");
//            write.println("<h2>" + city + "</h2>");
//
//            resp.sendRedirect("Success.jsp");

            req.setAttribute("name", name);
            req.setAttribute("city", city);

            RequestDispatcher rd = req.getRequestDispatcher("Success.jsp");
            rd.forward(req, resp);
        }else {
            write.println("<h3>Please provided Username and city!<h3>");
            write.close();
        }



    }
}
