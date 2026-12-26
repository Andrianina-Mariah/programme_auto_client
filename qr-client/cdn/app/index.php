<?php

$idPatient = $_GET['id'] ?? null;

if (!$idPatient || !ctype_digit($idPatient)) {
    http_response_code(400);
    die("Identifiant du patient invalide.");
}

$urlApi = "http://localhost:8080/api/patients/" . $idPatient;

$ch = curl_init($urlApi);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
curl_setopt($ch, CURLOPT_TIMEOUT, 10);

$response = curl_exec($ch);
$httpCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);
$erreur = curl_error($ch);

curl_close($ch);

if ($response === false || $httpCode !== 200) {
    http_response_code(404);
    die("Patient introuvable ou API indisponible : " . htmlspecialchars($erreur));
}

$patient = json_decode($response, true);

if (!$patient) {
    die("Impossible de lire les informations du patient.");
}

function afficher($valeur) {
    return htmlspecialchars((string)($valeur ?? "Non renseigné"));
}
?>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche patient</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 25px;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        .container {
            max-width: 750px;
            margin: 30px auto;
            background: white;
            padding: 30px;
            border-radius: 14px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
        }

        h1 {
            color: #176b87;
            text-align: center;
        }

        h2 {
            color: #176b87;
            font-size: 19px;
            border-bottom: 1px solid #e2e8f0;
            padding-bottom: 10px;
            margin-top: 30px;
        }

        .info {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
        }

        .item {
            background: #f8fafc;
            padding: 14px;
            border-radius: 8px;
        }

        .label {
            display: block;
            color: #64748b;
            font-size: 13px;
            margin-bottom: 6px;
        }

        .value {
            font-weight: bold;
        }

        .consultation {
            background: #f8fafc;
            padding: 18px;
            margin-bottom: 15px;
            border-radius: 10px;
        }

        .consultation p {
            margin: 8px 0;
        }

        @media (max-width: 550px) {
            body {
                padding: 12px;
            }

            .container {
                padding: 20px;
                margin: 10px auto;
            }

            .info {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Fiche du patient</h1>

    <h2>Informations personnelles</h2>

    <div class="info">
        <div class="item">
            <span class="label">Identifiant</span>
            <span class="value"><?= afficher($patient['id']) ?></span>
        </div>

        <div class="item">
            <span class="label">Nom</span>
            <span class="value"><?= afficher($patient['nom']) ?></span>
        </div>

        <div class="item">
            <span class="label">Prénom</span>
            <span class="value"><?= afficher($patient['prenom']) ?></span>
        </div>

        <div class="item">
            <span class="label">Date de naissance</span>
            <span class="value"><?= afficher($patient['dateNaissance']) ?></span>
        </div>
    </div>

    <h2>Consultations</h2>

    <?php if (!empty($patient['consultations'])): ?>

        <?php foreach ($patient['consultations'] as $consultation): ?>

            <div class="consultation">

                <p><strong>Date :</strong>
                    <?= afficher($consultation['dateConsultation']) ?>
                </p>

                <p><strong>Heure :</strong>
                    <?= afficher($consultation['heureConsultation']) ?>
                </p>

                <p><strong>Médecin :</strong>
                    <?= afficher($consultation['medecin']['prenom'] ?? '') ?>
                    <?= afficher($consultation['medecin']['nom'] ?? '') ?>
                </p>

                <p><strong>Établissement :</strong>
                    <?= afficher($consultation['etablissement']['nom'] ?? '') ?>
                </p>

                <?php if (!empty($consultation['parametre'])): ?>
                    <h3>Paramètres médicaux</h3>

                    <p>Température :
                        <?= afficher($consultation['parametre']['temperature']) ?> °C
                    </p>

                    <p>Tension :
                        <?= afficher($consultation['parametre']['tension']) ?>
                    </p>

                    <p>Poids :
                        <?= afficher($consultation['parametre']['poids']) ?> kg
                    </p>

                    <p>Pouls :
                        <?= afficher($consultation['parametre']['pouls']) ?>
                    </p>
                <?php endif; ?>

                <?php if (!empty($consultation['ordonnance']['medicaments'])): ?>
                    <h3>Ordonnance</h3>

                    <?php foreach ($consultation['ordonnance']['medicaments'] as $ligne): ?>
                        <p>
                            <strong>
                                <?= afficher($ligne['medicament']['libelle'] ?? '') ?>
                            </strong>
                            — <?= afficher($ligne['posologie']) ?>
                        </p>
                    <?php endforeach; ?>
                <?php endif; ?>

            </div>

        <?php endforeach; ?>

    <?php else: ?>

        <p>Aucune consultation enregistrée.</p>

    <?php endif; ?>

</div>

</body>
</html>