package tp;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;
// Exécuté une seule fois, au démarrage de l'application
@WebListener
public class InitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        Map<Integer, Etudiant> etudiants = new ConcurrentSkipListMap<>();
        etudiants.put(1, new Etudiant(1, "Sara", "Informatique"));
        etudiants.put(2, new Etudiant(2, "Omar", "Réseaux"));
        ctx.setAttribute("etudiants", etudiants); // la "base" en mémoire
        ctx.setAttribute("prochainId", new AtomicInteger(3)); // compteur d'id
    }
}