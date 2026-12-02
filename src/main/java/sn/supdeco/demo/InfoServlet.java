package sn.supdeco.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class InfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String serverInfo = getServletContext().getServerInfo();
        String javaVersion = System.getProperty("java.version");
        String contextPath = req.getContextPath();

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"fr\">");
            out.println("<head>");
            out.println("  <meta charset=\"UTF-8\">");
            out.println("  <title>Infos Serveur</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <h1>Informations Serveur</h1>");
            out.println("  <p><strong>ServerInfo :</strong> " + serverInfo + "</p>");
            out.println("  <p><strong>Java Version :</strong> " + javaVersion + "</p>");
            out.println("  <p><a href=\"" + contextPath + "/\">Retour à la page d'accueil</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}