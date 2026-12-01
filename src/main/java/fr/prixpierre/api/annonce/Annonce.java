package fr.prixpierre.api.annonce;

import java.time.LocalDate;

/**
 * Annonce immobilière publiée sur PrixPierre.
 *
 * @param etage étage du bien, {@code null} pour une maison ou quand l'information est absente
 * @param prix  prix affiché actuel, en euros
 */
public record Annonce(
        String id,
        LocalDate datePublication,
        String ville,
        String codePostal,
        String typeBien,
        double surface,
        int nbPieces,
        Integer etage,
        int prix,
        String description) {

    /** Prix au m², arrondi à l'euro. */
    public long prixAuM2() {
        return Math.round(prix / surface);
    }
}
