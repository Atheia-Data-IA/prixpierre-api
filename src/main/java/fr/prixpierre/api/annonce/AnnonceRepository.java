package fr.prixpierre.api.annonce;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class AnnonceRepository {

    private static final String COLONNES = """
            id, date_publication, ville, code_postal, type_bien, surface, nb_pieces, etage, prix, description
            """;

    private final JdbcClient jdbc;

    public AnnonceRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<Annonce> findAll(String ville) {
        if (ville == null || ville.isBlank()) {
            return jdbc.sql("SELECT " + COLONNES + " FROM annonce ORDER BY date_publication DESC")
                    .query(Annonce.class)
                    .list();
        }
        return jdbc.sql("SELECT " + COLONNES + " FROM annonce WHERE ville = :ville ORDER BY date_publication DESC")
                .param("ville", ville)
                .query(Annonce.class)
                .list();
    }

    public Optional<Annonce> findById(String id) {
        return jdbc.sql("SELECT " + COLONNES + " FROM annonce WHERE id = :id")
                .param("id", id)
                .query(Annonce.class)
                .optional();
    }
}
