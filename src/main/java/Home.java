// Import required java libraries
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
// ExtendHttpServlet class
public class Home extends HttpServlet {
protected void service(HttpServletRequest request, HttpServletResponse 
response)throws ServletException, IOException {
response.setContentType("text/html;charset=UTF-8");
PrintWriter out = response.getWriter();
try {
 // TODO output your page here
out.print("<html>");
out.print("<head>");
out.print("<title>Home Page</title>"); 
out.print("</head>");
out.print("<body>");
out.print("<h1> Student Profile Registration Home Page</h1>");
out.println("</body>");
out.println("</html>");
 } catch(Exception e) { 
out.print(e.getMessage());
 }
 } }