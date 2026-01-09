CREATE DATABASE gestion_ocp;

USE gestion_ocp;

CREATE TABLE IF NOT EXISTS Employe (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    date_entree VARCHAR(50) NOT NULL,
    type_employe VARCHAR(50) NOT NULL,
    valeur DOUBLE NOT NULL,
    salaire DOUBLE NOT NULL,
    a_risque BOOLEAN DEFAULT FALSE
);