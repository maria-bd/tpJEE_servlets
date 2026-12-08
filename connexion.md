
#### C2 — `Connexion.java` and `/test-db`

**EN** — Expected output of `/test-db`: `Connexion OK : MySQL 8.x...` or `MariaDB 10.x...`. The `static` block is optional with JDBC 4+, but it removes any doubt about driver registration inside Tomcat.
**FR** — Résultat attendu de `/test-db` : `Connexion OK : MySQL 8.x...` ou `MariaDB 10.x...`. Le bloc `static` est facultatif avec JDBC 4+, mais il supprime tout doute sur l'enregistrement du driver dans Tomcat.

```java
package tp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

    private static final String URL =
        "jdbc:mysql://localhost:3306/tp_etudiants"
        + "?useUnicode=true&characterEncoding=UTF-8"
        + "&allowPublicKeyRetrieval=true&sslMode=DISABLED";
    private static final String USER = "root";
    private static final String PASSWORD = "";   // XAMPP : vide par défaut

    // Charge explicitement le driver (facultatif depuis JDBC 4, mais sans risque)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```

```java
package tp;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/test-db")
public class TestDbServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/plain;charset=UTF-8");

        try (Connection cx = Connexion.getConnection()) {
            resp.getWriter().println("Connexion OK : "
                + cx.getMetaData().getDatabaseProductName() + " "
                + cx.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().println("Connexion impossible : " + e.getMessage());
        }
    }
}
```

#### C3 — `EtudiantDao.java`

**EN** — `modifier` and `supprimer` return `true` when at least one row was touched: this is how the servlet knows whether to answer 200 or 404.
**FR** — `modifier` et `supprimer` renvoient `true` si au moins une ligne a été touchée : c'est ainsi que la servlet sait s'il faut répondre 200 ou 404.

```java
package tp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDao {

    public List<Etudiant> lister() throws SQLException {
        String sql = "SELECT id, nom, filiere FROM etudiant ORDER BY id";
        List<Etudiant> liste = new ArrayList<>();

        try (Connection cx = Connexion.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Etudiant(rs.getInt("id"),
                                       rs.getString("nom"),
                                       rs.getString("filiere")));
            }
        }
        return liste;
    }

    // Renvoie l'id généré par MySQL (AUTO_INCREMENT)
    public int ajouter(String nom, String filiere) throws SQLException {
        String sql = "INSERT INTO etudiant (nom, filiere) VALUES (?, ?)";

        try (Connection cx = Connexion.getConnection();
             PreparedStatement ps =
                 cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nom);
            ps.setString(2, filiere);
            ps.executeUpdate();

            try (ResultSet cles = ps.getGeneratedKeys()) {
                return cles.next() ? cles.getInt(1) : -1;
            }
        }
    }

    // true si au moins une ligne a été modifiée (l'id existe)
    public boolean modifier(int id, String nom, String filiere) throws SQLException {
        String sql = "UPDATE etudiant SET nom = ?, filiere = ? WHERE id = ?";

        try (Connection cx = Connexion.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setString(1, nom);
            ps.setString(2, filiere);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        }
    }

    // true si une ligne a été supprimée (l'id existait)
    public boolean supprimer(int id) throws SQLException {
        String sql = "DELETE FROM etudiant WHERE id = ?";

        try (Connection cx = Connexion.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
```
