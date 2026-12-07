package tp;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/ajouter")
public class AjouterServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        // 1. encodage de la requête (avant getParameter)
        req.setCharacterEncoding("UTF-8");

        // 2. lecture des paramètres
        String nom = req.getParameter("nom");
        String filiere = req.getParameter("filiere");

        // (le type et l'encodage de la réponse se fixent avant getWriter)
        resp.setContentType("text/plain;charset=UTF-8");

        // 3. validation -> 400
        if (nom == null || nom.isBlank() || filiere == null || filiere.isBlank()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("Erreur : nom et filiere sont obligatoires");
            return;
        }

        // 4. récupérer la Map et le compteur
        Map<Integer, Etudiant> etudiants =
                (Map<Integer, Etudiant>) getServletContext().getAttribute("etudiants");
        AtomicInteger compteur =
                (AtomicInteger) getServletContext().getAttribute("prochainId");

        // 5. créer et ajouter
        int id = compteur.getAndIncrement();
        etudiants.put(id, new Etudiant(id, nom, filiere));

        // 6. statut 201 + confirmation
        resp.setStatus(HttpServletResponse.SC_CREATED);
        resp.getWriter().println("Etudiant ajouté : " + id + " | " + nom + " | " + filiere);
    }
}
