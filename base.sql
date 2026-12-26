-- Active: 1795501256479@@127.0.0.1@3306@gestion_patient
CREATE DATABASE gestion_patient;
USE gestion_patient;

CREATE TABLE patient (
    id_patient INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(50),
    date_naissance DATE,
    sexe VARCHAR(20),
    telephone VARCHAR(30),
    email VARCHAR(150)
);

INSERT INTO patient (nom, prenom, date_naissance, sexe, telephone, email) VALUES
('Doe', 'John', '1980-01-15', 'Masculin', '0345897125', 'john.doe@example.com'),
('Smith', 'Jane', '1990-05-20', 'Féminin', '0345897126', 'jane.smith@example.com'),
('Brown', 'Michael', '1975-09-10', 'Masculin', '0345897127', 'michael.brown@example.com');

-- 1. Medecin
CREATE TABLE medecin (
    id_medecin INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    specialite VARCHAR(100)
);

-- 2. Etablissement medical
CREATE TABLE etablissement_medical (
    id_etablissement INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    adresse VARCHAR(255)
);

-- 3. Consultation
CREATE TABLE consultation (
    id_consultation INT AUTO_INCREMENT PRIMARY KEY,
    id_medecin INT NOT NULL,
    id_etablissement INT NOT NULL,
    id_patient BIGINT NOT NULL,
    date_consultation DATE NOT NULL,
    heure_consultation TIME NOT NULL,

    FOREIGN KEY (id_medecin)
        REFERENCES medecin(id_medecin),

    FOREIGN KEY (id_etablissement)
        REFERENCES etablissement_medical(id_etablissement),

    FOREIGN KEY (id_patient)
        REFERENCES patient(id_patient)
) ENGINE=InnoDB;

-- 4. Parametre
CREATE TABLE parametre (
    id_parametre INT AUTO_INCREMENT PRIMARY KEY,
    id_consultation INT NOT NULL UNIQUE,
    temperature DECIMAL(4,1),
    tension VARCHAR(20),
    poids DECIMAL(5,2),
    pouls INT,

    FOREIGN KEY (id_consultation)
        REFERENCES consultation(id_consultation)
);

-- 5. Ordonnance
CREATE TABLE ordonnance (
    id_ordonnance INT AUTO_INCREMENT PRIMARY KEY,
    id_consultation INT NOT NULL UNIQUE,

    FOREIGN KEY (id_consultation)
        REFERENCES consultation(id_consultation)
);

-- 6. Medicament
CREATE TABLE medicament (
    id_medicament INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(150) NOT NULL
);

-- 7. Association ordonnance / medicament
CREATE TABLE ordonnance_medicament (
    id_ordonnance INT NOT NULL,
    id_medicament INT NOT NULL,
    posologie TEXT NOT NULL,

    PRIMARY KEY (id_ordonnance, id_medicament),

    FOREIGN KEY (id_ordonnance)
        REFERENCES ordonnance(id_ordonnance),

    FOREIGN KEY (id_medicament)
        REFERENCES medicament(id_medicament)
);

INSERT INTO medecin (nom, prenom, specialite) VALUES
('Rakoto', 'Jean', 'Médecine générale'),
('Rabe', 'Marie', 'Cardiologie');

INSERT INTO etablissement_medical (nom, adresse) VALUES
('Centre médical Analamahitsy', 'Analamahitsy'),
('Clinique Anosy', 'Anosy');

INSERT INTO medicament (libelle) VALUES
('Paracétamol'),
('Amoxicilline'),
('Ibuprofène');

SELECT * FROM consultation;
SELECT * FROM ordonnance;