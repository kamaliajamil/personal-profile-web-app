import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        // --- Start of HTML Output with Unique Sectioned Design (New Light Background) ---
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Profile Details</title>");
        // Link to Roboto Font
        out.println("<link href='https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap' rel='stylesheet'>");
        out.println("<style>");
        
        // Define colors based on #0c9468 (Base Green is #0c9468)
        out.println(":root {");
        out.println("    --primary-color: #0c9468;"); // Base Dark Green (Header/Accent)
        out.println("    --light-background: #e9f8f3;"); // NEW: Very light tint of the base color
        out.println("    --card-bg-color: #ffffff;"); 
        out.println("    --data-bg-color: #f7fcfb;"); // Very light tint for data row background
        out.println("    --accent-color: #0fb37d;"); // A slightly brighter green for hover/highlights
        out.println("    --text-color: #2c3e50;"); 
        out.println("}");

        out.println("body {");
        out.println("    font-family: 'Roboto', sans-serif;");  
        out.println("    background-color: var(--light-background);"); // APPLIED NEW LIGHT BACKGROUND
        out.println("    display: flex;");
        out.println("    justify-content: center;");
        out.println("    align-items: center;");
        out.println("    min-height: 100vh;");
        out.println("    margin: 0;");
        out.println("    padding: 20px;");
        out.println("}");
        
        out.println(".profile-card {");
        out.println("    background-color: var(--card-bg-color);"); 
        out.println("    border-radius: 16px;"); 
        out.println("    box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);"); // Softer shadow on light background
        out.println("    width: 100%;");
        out.println("    max-width: 650px;");
        out.println("    overflow: hidden;"); 
        out.println("}");

        out.println(".header-section {");
        out.println("    background-color: var(--primary-color);"); // Dark green header bar
        out.println("    color: white;");
        out.println("    padding: 25px 30px;");
        out.println("    text-align: center;");
        out.println("}");
        
        out.println(".header-section h1 {");
        out.println("    color: white;");
        out.println("    margin: 0;");
        out.println("    font-size: 32px;");
        out.println("    font-weight: 700;");
        out.println("}");
        
        out.println(".content-section {");
        out.println("    padding: 20px 0;");
        out.println("}");

        // Unique Data Item Styling (The "Accordion" Look)
        out.println(".data-item {");
        out.println("    display: flex;");
        out.println("    padding: 15px 30px;");
        out.println("    border-bottom: 1px solid #eee;");
        out.println("    align-items: center;");
        out.println("    transition: background-color 0.3s;");
        out.println("}");

        out.println(".data-item:nth-child(even) {");
        out.println("    background-color: var(--data-bg-color);"); 
        out.println("}");
        
        out.println(".data-item:hover {");
        out.println("    background-color: var(--accent-color);"); // Green hover effect
        out.println("    color: white !important;"); 
        out.println("}");
        
        out.println(".data-item:hover .label, .data-item:hover .value {");
        out.println("    color: white !important;"); 
        out.println("}");

        out.println(".label {");
        out.println("    font-weight: 500;"); 
        out.println("    color: var(--primary-color);"); // Label color
        out.println("    min-width: 150px;");
        out.println("    text-transform: uppercase;");
        out.println("    font-size: 0.85em;");
        out.println("}");

        out.println(".value {");
        out.println("    flex-grow: 1;");
        out.println("    color: var(--text-color);"); // Data color
        out.println("}");
        
        out.println(".intro-section {");
        out.println("    padding: 30px;");
        out.println("    border-top: 5px solid var(--accent-color);");
        out.println("    background-color: #fcfcfc;");
        out.println("    border-radius: 0 0 16px 16px;");
        out.println("}");

        out.println(".intro-section h3 {");
        out.println("    color: var(--primary-color);");
        out.println("    margin-top: 0;");
        out.println("    border-bottom: 2px solid #eee;");
        out.println("    padding-bottom: 10px;");
        out.println("}");

        out.println(".intro-section p {");
        out.println("    color: #555;");
        out.println("    line-height: 1.6;");
        out.println("    margin: 0;");
        out.println("}");
        
        out.println("</style>");
        out.println("</head>");
        
        out.println("<body>");
        out.println("<div class=\"profile-card\">");
        
        // Header Section
        out.println("<div class=\"header-section\">");
        out.println("<h1>Profile Summary Report</h1>");
        out.println("</div>");
        
        // Content Section (Data Items)
        out.println("<div class=\"content-section\">");
        
        out.println("<div class=\"data-item\">");
        out.println("<div class=\"label\">Name</div>");
        out.println("<div class=\"value\">" + name + "</div>");
        out.println("</div>");
        
        out.println("<div class=\"data-item\">");
        out.println("<div class=\"label\">Student ID</div>");
        out.println("<div class=\"value\">" + studentId + "</div>");
        out.println("</div>");
        
        out.println("<div class=\"data-item\">");
        out.println("<div class=\"label\">Program</div>");
        out.println("<div class=\"value\">" + program + "</div>");
        out.println("</div>");
        
        out.println("<div class=\"data-item\">");
        out.println("<div class=\"label\">Email</div>");
        out.println("<div class=\"value\">" + email + "</div>");
        out.println("</div>");
        
        out.println("<div class=\"data-item\">");
        out.println("<div class=\"label\">Hobbies</div>");
        out.println("<div class=\"value\">" + hobbies + "</div>");
        out.println("</div>");
        
        out.println("</div>"); // Close content-section
        
        // Introduction Section (Set apart)
        out.println("<div class=\"intro-section\">");
        out.println("<h3>Self Introduction</h3>");
        out.println("<p>" + intro + "</p>");
        out.println("</div>");
        
        out.println("</div>"); // Close profile-card
        out.println("</body>");
        out.println("</html>");
        // --- End of HTML Output ---
    }
}