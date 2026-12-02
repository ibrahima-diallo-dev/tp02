package sn.supdeco.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AccueilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String nomComplet = "Ibrahima Saidou Diallo";
        LocalDateTime maintenant = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dateHeureFormatee = maintenant.format(formatter);
        String contextPath = req.getContextPath();

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"fr\">");
            out.println("<head>");
            out.println("  <meta charset=\"UTF-8\">");
            out.println("  <title>Accueil - Supdeco</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <img src=\"" + contextPath + "/images/supdeco.png\" alt=\"Logo Supdeco\" width=\"180\">");
            out.println("  <h1>Atelier JEE - Accueil</h1>");
            out.println("  <p><strong>Nom et prénom :</strong> " + nomComplet + "</p>");
            out.println("  <p><strong>Date et heure actuelles :</strong> " + dateHeureFormatee + "</p>");
            out.println("  <p><a href=\"" + contextPath + "/\">Retour à la page d'accueil</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}