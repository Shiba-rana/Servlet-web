import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/register")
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
}
