CREATE TABLE annonce (
    id               VARCHAR(20)   PRIMARY KEY,
    date_publication DATE          NOT NULL,
    ville            VARCHAR(80)   NOT NULL,
    code_postal      VARCHAR(5)    NOT NULL,
    type_bien        VARCHAR(20)   NOT NULL,
    surface          DOUBLE        NOT NULL,
    nb_pieces        INT           NOT NULL,
    etage            INT,
    prix             INT           NOT NULL,
    description      VARCHAR(2000) NOT NULL
);

-- Historique des prix affichés : une ligne par changement de prix.
-- Aucune route de l'API ne l'expose pour l'instant.
CREATE TABLE historique_prix (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_annonce      VARCHAR(20) NOT NULL REFERENCES annonce (id),
    date_changement DATE        NOT NULL,
    prix            INT         NOT NULL
);
