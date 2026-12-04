package kaushik;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EditServlet")
public class Editservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));
        emp e = empDao.getEmployeeById(id);

        out.println("<h1>Edit Form:</h1>");
        out.println("<form action='EditServlet' method='post'>");
        out.println("<input type='hidden' name='id' value='" + e.getId() + "'>");

        out.println("Name: <input type='text' name='name' value='" + esc(e.getName()) + "' required>");
        out.println("<br><br>");

        out.println("Email: <input type='email' name='email' value='" + esc(e.getEmail()) + "' required>");
        out.println("<br><br>");

        out.println("Gender: ");
        out.println("<input type='radio' name='gender' value='Male' " + checked(e.getGender(), "Male") + " required> Male ");
        out.println("<input type='radio' name='gender' value='Female' " + checked(e.getGender(), "Female") + "> Female ");
        out.println("<input type='radio' name='gender' value='Other' " + checked(e.getGender(), "Other") + "> Other");
        out.println("<br><br>");

        out.println("Country: ");
        out.println("<select name='country' style='width: 150px;' required>");
        out.println("<option value=''>Select Country</option>");
        out.println("<option value='India' " + selected(e.getCountry(), "India") + ">India</option>");
        out.println("<option value='USA' " + selected(e.getCountry(), "USA") + ">USA</option>");
        out.println("<option value='PAK' " + selected(e.getCountry(), "PAK") + ">Pakistan</option>");
        out.println("<option value='Other' " + selected(e.getCountry(), "Other") + ">Other</option>");
        out.println("</select>");
        out.println("<br><br>");

        out.println("<input type='submit' value='Update'>");
        out.println("</form>");
        out.close();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        emp e = new emp();
        e.setId(Integer.parseInt(request.getParameter("id")));
        e.setName(request.getParameter("name"));
        e.setEmail(request.getParameter("email"));
        e.setGender(request.getParameter("gender"));
        e.setCountry(request.getParameter("country"));

        empDao.update(e);
        response.sendRedirect("viewServlet");
    }

    private static String checked(String current, String value) {
        return value.equals(current) ? "checked" : "";
    }

    private static String selected(String current, String value) {
        return value.equals(current) ? "selected" : "";
    }

    // stops quotes/angle brackets in data from breaking the HTML
    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("'", "&#39;").replace("\"", "&quot;");
    }
}